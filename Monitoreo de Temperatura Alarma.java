mDatabase.child("camion/temperatura").addValueEventListener(new ValueEventListener() {
    @Override
    public void onDataChange(DataSnapshot snapshot) {
        double temp = snapshot.getValue(Double.class);
        if (temp > -18.0) { // Límite de cadena de frío
            lanzarNotificacionAlarma(temp);
        }
    }
    // ...
});
