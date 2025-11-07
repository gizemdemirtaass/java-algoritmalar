package org.example;

public class Algoritma26 {

        public static void main(String[] args) {
            int[][] sudoku = {
                    {5,3,4,6,7,8,9,1,2},
                    {6,7,2,1,9,5,3,4,8},
                    {1,9,8,3,4,2,5,6,7},
                    {8,5,9,7,6,1,4,2,3},
                    {4,2,6,8,5,3,7,9,1},
                    {7,1,3,9,2,4,8,5,6},
                    {9,6,1,5,3,7,2,8,4},
                    {2,8,7,4,1,9,6,3,5},
                    {3,4,5,2,8,6,1,7,9}
            };

            System.out.println(isValidSudoku(sudoku) ? "Sudoku geçerli ✅" : "Sudoku hatalı ❌");
        }

        static boolean isValidSudoku(int[][] grid) {
            // Satır ve sütun kontrolü
            for (int i = 0; i < 9; i++) {
                boolean[] row = new boolean[10];
                boolean[] col = new boolean[10];
                for (int j = 0; j < 9; j++) {
                    int r = grid[i][j];
                    int c = grid[j][i];
                    if (row[r] || col[c]) return false;
                    row[r] = col[c] = true;
                }
            }

            // 3x3 kutular kontrolü
            for (int i = 0; i < 9; i += 3) {
                for (int j = 0; j < 9; j += 3) {
                    boolean[] seen = new boolean[10];
                    for (int r = 0; r < 3; r++) {
                        for (int c = 0; c < 3; c++) {
                            int num = grid[i + r][j + c];
                            if (seen[num]) return false;
                            seen[num] = true;
                        }
                    }
                }
            }
            return true;
        }
    }

//Sudoku Kontrol Algoritması (Çözüm Doğru mu?)
//
//9×9 sudoku çözümünün kurallara uyup uymadığını kontrol eder.
//
//🔍 Mantık:
//
//Her satırda 1–9 arası sayılar 1’er kez olmalı
//
//Her sütunda da aynı şekilde
//
//Her 3×3 kutucukta da tekrar olmamalı
