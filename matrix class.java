/**
 * Класс Matrix для работы с матрицами на Java
 * удовлетворяющий всем указанным условиям
 */
public class Matrix {
    
    // Массив для хранения матрицы
    private int[][] matrix;
    
 
    // КОНСТРУКТОР
 
    public Matrix(int rows, int cols) {
        matrix = new int[rows][cols];
    }
    
    public Matrix(int[][] data) {
        matrix = data;
    }
    
 
    // МЕТОД 1: СЛОЖЕНИЕ МАТРИЦ

    public Matrix addMatrix(Matrix other) {
        // Проверка размерностей
        if (this.matrix.length != other.matrix.length || 
            this.matrix[0].length != other.matrix[0].length) {
            throw new IllegalArgumentException("Матрицы должны иметь одинаковую размерность");
        }
        
        // Создаем результирующую матрицу
        int rows = this.matrix.length;
        int cols = this.matrix[0].length;
        int[][] result = new int[rows][cols];
        
        // Сложение матриц
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = this.matrix[i][j] + other.matrix[i][j];
            }
        }
        
        return new Matrix(result);
    }
    
  
    // МЕТОД 2: ВЫЧИТАНИЕ МАТРИЦ
 
    public Matrix subtractMatrix(Matrix other) {
        // Проверка размерностей
        if (this.matrix.length != other.matrix.length || 
            this.matrix[0].length != other.matrix[0].length) {
            throw new IllegalArgumentException("Матрицы должны иметь одинаковую размерность");
        }
        
        // Создаем результирующую матрицу
        int rows = this.matrix.length;
        int cols = this.matrix[0].length;
        int[][] result = new int[rows][cols];
        
        // Вычитание матриц
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = this.matrix[i][j] - other.matrix[i][j];
            }
        }
        
        return new Matrix(result);
    }
    
   
    // МЕТОД 3: УМНОЖЕНИЕ МАТРИЦ
 
    public Matrix multiplyMatrix(Matrix other) {
        // Проверка размерностей для умножения
        if (this.matrix[0].length != other.matrix.length) {
            throw new IllegalArgumentException("Количество столбцов первой матрицы должно равно количеству строк второй матрицы");
        }
        
        // Создаем результирующую матрицу
        int rows = this.matrix.length;
        int cols = other.matrix[0].length;
        int intermediate = this.matrix[0].length;
        int[][] result = new int[rows][cols];
        
        // Умножение матриц
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < intermediate; k++) {
                    result[i][j] += this.matrix[i][k] * other.matrix[k][j];
                }
            }
        }
        
        return new Matrix(result);
    }
    
 
    // МЕТОД 4: ПЕЧАТЬ МАТРИЦЫ В КОНСоль

    public void printMatrix() {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d ", matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
 
    // МЕТОД УСТАНОВКИ ЭЛЕМЕНА
    public void setElement(int row, int col, int value) {
        if (row >= 0 && row < matrix.length && col >= 0 && col < matrix[0].length) {
            matrix[row][col] = value;
        } else {
            throw new IllegalArgumentException("Некорректные индексы");
        }
    }
    

    // МЕТОД ДОСТУПА К ЭЛЕМЕНТУ

    public int getElement(int row, int col) {
        if (row >= 0 && row < matrix.length && col >= 0 && col < matrix[0].length) {
            return matrix[row][col];
        } else {
            throw new IllegalArgumentException("Некорректные индексы");
        }
    }
    
  
    // МЕТОД ВОЗВРАТА РАЗМЕРОВ
 
    public int getRows() {
        return matrix.length;
    }
    
    public int getCols() {
        return matrix[0].length;
    }
    
   
    // ГЛАВНЫЙ МЕТОД - ТЕСТЫ
    
    public static void main(String[] args) {
        System.out.println("=== ТЕСТЫ КЛАССА MATRIX ===\n");
        
        // Создание матрицы 1
        System.out.println("Матрица A:");
        Matrix matrixA = new Matrix(3, 3);
        matrixA.setElement(0, 0, 1); matrixA.setElement(0, 1, 2); matrixA.setElement(0, 2, 3);
        matrixA.setElement(1, 0, 4); matrixA.setElement(1, 1, 5); matrixA.setElement(1, 2, 6);
        matrixA.setElement(2, 0, 7); matrixA.setElement(2, 1, 8); matrixA.setElement(2, 2, 9);
        matrixA.printMatrix();
        
        // Создание матрицы 2
        System.out.println("Матрица B:");
        Matrix matrixB = new Matrix(3, 3);
        matrixB.setElement(0, 0, 9); matrixB.setElement(0, 1, 8); matrixB.setElement(0, 2, 7);
        matrixB.setElement(1, 0, 6); matrixB.setElement(1, 1, 5); matrixB.setElement(1, 2, 4);
        matrixB.setElement(2, 0, 3); matrixB.setElement(2, 1, 2); matrixB.setElement(2, 2, 1);
        matrixB.printMatrix();
        
        // Сложение матриц
        System.out.println("Матрица A + B:");
        Matrix sumMatrix = matrixA.addMatrix(matrixB);
        sumMatrix.printMatrix();
        
        // Вычитание матриц
        System.out.println("Матрица A - B:");
        Matrix subtractMatrix = matrixA.subtractMatrix(matrixB);
        subtractMatrix.printMatrix();
        
        // Умножение матриц
        System.out.println("Матрица A * B:");
        Matrix multiplyMatrix = matrixA.multiplyMatrix(matrixB);
        multiplyMatrix.printMatrix();
        
        // Тест с матрицами разной размерности
        System.out.println("\nТест с матрицами разной размерности:");
        Matrix matrixC = new Matrix(2, 3);
        matrixC.setElement(0, 0, 1); matrixC.setElement(0, 1, 2); matrixC.setElement(0, 2, 3);
        matrixC.setElement(1, 0, 4); matrixC.setElement(1, 1, 5); matrixC.setElement(1, 2, 6);
        matrixC.printMatrix();
        
        Matrix matrixD = new Matrix(3, 2);
        matrixD.setElement(0, 0, 7); matrixD.setElement(0, 1, 8);
        matrixD.setElement(1, 0, 9); matrixD.setElement(1, 1, 10);
        matrixD.setElement(2, 0, 11); matrixD.setElement(2, 1, 12);
        matrixD.printMatrix();
        
        System.out.println("Матрица C * D:");
        Matrix multiplyCD = matrixC.multiplyMatrix(matrixD);
        multiplyCD.printMatrix();
    }
}