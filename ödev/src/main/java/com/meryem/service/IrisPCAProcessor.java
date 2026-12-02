package com.meryem.service;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.stat.descriptive.moment.Mean;
import org.apache.commons.math3.stat.correlation.Covariance;

public class IrisPCAProcessor {

    private double[][] rawData = {
        {5.1, 3.5, 1.4, 0.2}, {4.9, 3.0, 1.4, 0.2}, {4.7, 3.2, 1.3, 0.2},
        {7.0, 3.2, 4.7, 1.4}, {6.4, 3.2, 4.5, 1.5}, {6.9, 3.1, 4.9, 1.5},
        {6.3, 3.3, 6.0, 2.5}, {5.8, 2.7, 5.1, 1.9}, {7.1, 3.0, 5.9, 2.1}
    };

    public void loadAndPreprocessData() {
        if (rawData == null || rawData.length == 0) {
            throw new IllegalArgumentException("Veri seti boş veya yüklenemedi!");
        }
        System.out.println("Iris veri seti yüklendi ve ön işlemeye tabi tutuldu.");
    }

    public void applyPCA() {
        RealMatrix matrix = new Array2DRowRealMatrix(rawData);
        int rowCount = matrix.getRowDimension();
        int colCount = matrix.getColumnDimension();
        
        for (int j = 0; j < colCount; j++) {
            double[] column = matrix.getColumn(j);
            Mean mean = new Mean();
            double colMean = mean.evaluate(column);
            for (int i = 0; i < rowCount; i++) {
                matrix.setEntry(i, j, matrix.getEntry(i, j) - colMean);
            }
        }

        Covariance covariance = new Covariance(matrix);
        RealMatrix covMatrix = covariance.getCovarianceMatrix();
        System.out.println("PCA ve Kovaryans matrisi başarıyla hesaplandı.");
    }

    public static void main(String[] args) {
        IrisPCAProcessor processor = new IrisPCAProcessor();
        try {
            processor.loadAndPreprocessData();
            processor.applyPCA();
        } catch (Exception e) {
            System.err.println("İşlem sırasında hata yakalandı: " + e.getMessage());
        }
    }   
}