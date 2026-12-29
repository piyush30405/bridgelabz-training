package com.capgemini.training.programmingelement.level1;

class EarthVolume {
    public static void main(String[] args) {
        double radius = 6378;

        double volumeKm = (4.0 / 3.0) * Math.PI
                * radius * radius * radius;

        double volumeMiles = volumeKm / (1.6 * 1.6 * 1.6);

        System.out.println("The volume of Earth in cubic kilometers is "
                + volumeKm);

        System.out.println("The volume of Earth in cubic miles is "
                + volumeMiles);
    }
}
