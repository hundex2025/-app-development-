
        package com.example.myapp.chapter_3lab.Googlemap;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import android.annotation.SuppressLint;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapp.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import com.example.myapp.databinding.ActivityMapsBinding;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapsActivity extends FragmentActivity
        implements OnMapReadyCallback, LocationListener,
        GoogleMap.OnPoiClickListener {

    private GoogleMap mMap;
    private TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMapsBinding binding = ActivityMapsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        text = findViewById(R.id.text);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @SuppressLint("MissingPermission")
    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        mMap = googleMap;

        UiSettings mUiSettings = mMap.getUiSettings();

        // Display Jimma on the map
        LatLng jimma = new LatLng(7.673645, 36.836937);

        mMap.addMarker(
                new MarkerOptions()
                        .position(jimma)
                        .title("Marker in Jimma")
        );

        // Move camera to Jimma
        mMap.moveCamera(
                CameraUpdateFactory.newLatLngZoom(jimma, 15)
        );

        // Set satellite map
        mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);

        // Enable traffic
        mMap.setTrafficEnabled(true);

        // Enable indoor maps
        mMap.setIndoorEnabled(true);

        // Enable indoor level picker
        mUiSettings.setIndoorLevelPickerEnabled(true);

        // Enable compass and zoom controls
        mUiSettings.setCompassEnabled(true);
        mUiSettings.setZoomControlsEnabled(true);

        // Enable POI click listener
        mMap.setOnPoiClickListener(this);

        // Enable My Location layer only if permission is granted
        if (checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION)
                == android.content.pm.PackageManager.PERMISSION_GRANTED) {

            mMap.setMyLocationEnabled(true);
        }
    }

    // Display latitude and longitude
    @Override
    public void onLocationChanged(@NonNull Location location) {

        text.setText(
                "Lat: " + location.getLatitude() + "\nLong: " + location.getLongitude()
        );
    }

    // Search location
    public void searchLocation(View view) {

        EditText locationSearch = findViewById(R.id.edittxt);

        String location = locationSearch.getText().toString().trim();

        if (location.isEmpty()) {
            Toast.makeText(this, "Enter a location", Toast.LENGTH_SHORT).show();
            return;
        }

        Geocoder geocoder = new Geocoder(this, Locale.getDefault());

        try {

            List<Address> addressList =
                    geocoder.getFromLocationName(location, 1);

            if (addressList == null || addressList.isEmpty()) {
                Toast.makeText(this, "Location not found",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Address address = addressList.get(0);

            LatLng latLng = new LatLng(
                    address.getLatitude(),
                    address.getLongitude()
            );

            mMap.addMarker(
                    new MarkerOptions()
                            .position(latLng)
                            .title(location)
            );

            mMap.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(latLng, 15)
            );

            Toast.makeText(
                    this,
                    "Latitude: " + address.getLatitude() +
                            "\nLongitude: " + address.getLongitude(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (IOException e) {

            Toast.makeText(this,
                    "Unable to search location",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Handle Point of Interest clicks
    @Override
    public void onPoiClick(@NonNull PointOfInterest poi) {

        Toast.makeText(
                getApplicationContext(),
                "Clicked: " + poi.name +
                        "\nPlace ID: " + poi.placeId +
                        "\nLatitude: " + poi.latLng.latitude +
                        "\nLongitude: " + poi.latLng.longitude,
                Toast.LENGTH_LONG
        ).show();

        text.setText(
                "Latitude: " + poi.latLng.latitude +
                        "\nLongitude: " + poi.latLng.longitude
        );
    }
}
