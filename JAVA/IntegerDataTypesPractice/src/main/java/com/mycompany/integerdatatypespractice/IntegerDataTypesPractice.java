/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.integerdatatypespractice;

/**
 *
 * @author Atikul
 */
public class IntegerDataTypesPractice {

    public static void main(String[] args) {
        // ===================================
        // PART 1: INTEGER DATA TYPES
        // ===================================
        
        System.out.println("==== INTEGER DATA TYPES =====");
        
        byte myByte = 100;
        short myShort = 30000;
        int myInt = 100000;
        long myLong = 8_000_000_000L;
        
        System.out.println("Byte: " + myByte);
        System.out.println("Short: " + myShort);
        System.out.println("Int: " + myInt);
        System.out.println("Long: " + myLong);
        
        
        // ==================================
        // PART 2: WIDTH OF DATA TYPES
        // ==================================
        
        System.out.println("\n===== DATA TYPE WIDTH ======");
        
        System.out.println("Byte Width: " + Byte.SIZE + "bits");
        System.out.println("Short Width: " + Short.SIZE + "bits");
        System.out.println("Long Width: " + Integer.SIZE + "bits");
        System.out.println("Long Width: " + Long.SIZE + "bits");
        
        
        // ==================================
        // PART 3: MINIMUM AND MAXIMUM VALUES
        // ==================================
        
        System.out.println("\n===== MINIMUM AND MAXIMUM VALUES =====");
        
        System.out.println("Byte Minimum: " + Byte.MIN_VALUE);
        System.out.println("Byte Maximum: " + Byte.MAX_VALUE);
        
        System.out.println("Short Minimum: " + Byte.MIN_VALUE);
        System.out.println("Short Maximum: " + Byte.MAX_VALUE);
        
        System.out.println("Int Minimum: " + Byte.MIN_VALUE);
        System.out.println("Int Maximum: " + Byte.MAX_VALUE);
        
        System.out.println("Long Minimum: " + Byte.MIN_VALUE);
        System.out.println("Long Maximum: " + Byte.MAX_VALUE);
        
        
        // ============================================
        // PART 4: BYTE OVERFLOW
        // ============================================
        
        System.out.println("\n====== BYTE OVERFLOW ======");
        byte byteMax = 127;
        
        System.out.println("Before Overflow: " + byteMax);
        byteMax++;
       
        System.out.println("Before Overflow: " + byteMax);
        
        
        // =============================================
        // PART 5: BYTE UNDERFLOW
        // =============================================
        
        System.out.println("\n===== BYTE UNDERFLOW =====");
        
        byte byteMin = -128;
        System.out.println("Before Underflow: " + byteMin);
        
        byteMin--;
        System.out.println("After Underflow: " + byteMin);
        
        
        // ==============================================
        // PART 6: SHORT OVERFLOW
        // ==============================================
        
        System.out.println("\n====== SHORT OVERFLOW ======");
        
        Short shortMax = 32767;
        System.out.println("Before Overflow: " + shortMax);
        
        shortMax++;
        System.out.println("After Overflow: " + shortMax);
        
        
        // ============================================
        // PART 7: SHORT UNDERFLOW
        // ============================================
        
        System.out.println("\n====== SHORT UNDERFLOW ======");
        
        short shortMin = -32768;
        System.out.println("Before Underflow: " + shortMin);
        
        shortMin--;
        System.out.println("After Underflow: " + shortMin);
        
        
        // =============================================
        // PART 8: INT OVERFLOW AND UNDERFLOW
        // =============================================
        
        System.out.println("\n====== INT OVERFLOW =====");
        
        int intMax = Integer.MAX_VALUE;
        System.out.println("Before Overflow: " + intMax);
        
        intMax++;
        System.out.println("After Overflow: " + intMax);
        
        System.out.println("\n===== INT UNDERFLOW ======");
        
        int intMin = Integer.MIN_VALUE;
        System.out.println("Before Underflow: " + intMin);
        
        intMin--;
        System.out.println("After Underflow: " + intMin);
        
        
        // =======================================
        // PART 9: LONG OVERFLOW
        // =======================================
        
        System.out.println("\n===== LONG OVERFLOW ======");
        
        long longMax = Long.MAX_VALUE;
        System.out.println("Before Overflow: " + longMax);
        
        longMax++;
        System.out.println("After Overflow: " + longMax);
        
        
        // ========================================
        // PART 10: LONG UNDERFLOW
        // ========================================
        
        System.out.println("\n===== LONG UNDERFLOW ======");
        
        long longMin = Long.MIN_VALUE;
        System.out.println("Before Underflow: " + longMin);
        
        longMin--;
        System.out.println("After Underflow: " + longMin);
        
        
        // =======================================
        // PART 11: LONG LITERAL
        // =======================================
        
        System.out.println("\n===== LONG LITERAL =====");
        
        long population = 8_000_000_000L;
        
        System.out.println("Population: " + population);    
        
    }
}
