DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
    if (location != null) {
        Map<String, Object> data = new HashMap<>();
        data.put("latitud", location.getLatitude());
        data.put("longitud", location.getLongitude());
        mDatabase.child("Usuarios").child(mAuth.getUid()).setValue(data);
    }
});