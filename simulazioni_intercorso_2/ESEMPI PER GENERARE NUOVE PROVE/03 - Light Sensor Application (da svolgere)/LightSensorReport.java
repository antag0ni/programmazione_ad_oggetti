// Importare ulteriori package, ove necessario


?? class LightSensorReport ?? {

    //Attributi
    
    
    //Costruttore


    ?? addMeasure(??) {

        // completare
        
    }


    // Metodi
    
    ?? toString(??) {

        // completare
        
    }

    ?? exportReport(??) {
        
        // completare

    }

    ?? importReport(??) {
        
        // completare

    }
    
    
    // Non modificare questo metodo per il test
    public void populateReport(int n) {

        Random r = new Random();

        for (int i = 0; i < n; i++) {

            this.addMeasure(new LightSensorMeasure(LocalDateTime.of(2023, r.nextInt(11) + 1, r.nextInt(27) + 1, r.nextInt(23), r.nextInt(59)), r.nextDouble() * 100, r.nextInt(5)));

        }

    }

}
