package com.example.tripora;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tripora.models.Booking;
import com.example.tripora.models.TravelPackage;
import com.example.tripora.utils.Constants;
import com.example.tripora.utils.FirebaseManager;
import com.example.tripora.utils.SampleData;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BookingActivity extends AppCompatActivity {

    private TextInputEditText etBookingName, etBookingEmail, etTravelDate;
    private Spinner spinnerPackage, spinnerTravelers;
    private RadioGroup rgPayment;
    private SeekBar seekBarBudget;
    private TextView tvBudgetValue, tvEstimatedTotal;
    private CheckBox cbBookingTerms;
    private Button btnConfirmBooking;

    private List<TravelPackage> packageList;
    private TravelPackage selectedPackage;
    private int selectedTravelerCount = 1;
    private double estimatedTotal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        etBookingName = findViewById(R.id.etBookingName);
        etBookingEmail = findViewById(R.id.etBookingEmail);
        etTravelDate = findViewById(R.id.etTravelDate);
        spinnerPackage = findViewById(R.id.spinnerPackage);
        spinnerTravelers = findViewById(R.id.spinnerTravelers);
        rgPayment = findViewById(R.id.rgPayment);
        seekBarBudget = findViewById(R.id.seekBarBudget);
        tvBudgetValue = findViewById(R.id.tvBudgetValue);
        tvEstimatedTotal = findViewById(R.id.tvEstimatedTotal);
        cbBookingTerms = findViewById(R.id.cbBookingTerms);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        // Pre-fill email if logged in
        String email = FirebaseManager.getCurrentUserEmail();
        if (email != null && !email.isEmpty()) {
            etBookingEmail.setText(email);
        }

        // Default travel date to tomorrow
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String tomorrow = sdf.format(new Date(System.currentTimeMillis() + 86400000L));
        etTravelDate.setText(tomorrow);

        packageList = SampleData.getSamplePackages();
        setupPackageSpinner();
        setupTravelersSpinner();
        setupSeekBar();

        // Check if package passed from Intent
        TravelPackage passedPackage = (TravelPackage) getIntent().getSerializableExtra(Constants.EXTRA_PACKAGE);
        if (passedPackage != null) {
            for (int i = 0; i < packageList.size(); i++) {
                if (packageList.get(i).getPackageId().equals(passedPackage.getPackageId())) {
                    spinnerPackage.setSelection(i);
                    break;
                }
            }
        }

        btnConfirmBooking.setOnClickListener(v -> confirmBooking());
    }

    private void setupPackageSpinner() {
        List<String> names = new ArrayList<>();
        for (TravelPackage pkg : packageList) {
            names.add(pkg.getPackageName() + " ($" + (int)pkg.getPrice() + ")");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, names);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPackage.setAdapter(adapter);

        spinnerPackage.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedPackage = packageList.get(position);
                calculateTotal();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupTravelersSpinner() {
        List<String> travelerOptions = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            travelerOptions.add(i + (i == 1 ? " Traveler" : " Travelers"));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, travelerOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTravelers.setAdapter(adapter);

        spinnerTravelers.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedTravelerCount = position + 1;
                calculateTotal();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSeekBar() {
        seekBarBudget.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvBudgetValue.setText(String.format(Locale.getDefault(), "$%,d", progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void calculateTotal() {
        if (selectedPackage != null) {
            estimatedTotal = selectedPackage.getPrice() * selectedTravelerCount;
            tvEstimatedTotal.setText(String.format(Locale.getDefault(), "$%,.2f", estimatedTotal));
        }
    }

    private void confirmBooking() {
        String name = etBookingName.getText() != null ? etBookingName.getText().toString().trim() : "";
        String email = etBookingEmail.getText() != null ? etBookingEmail.getText().toString().trim() : "";
        String date = etTravelDate.getText() != null ? etTravelDate.getText().toString().trim() : "";

        if (TextUtils.isEmpty(name)) {
            etBookingName.setError("Traveler name is required");
            etBookingName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            etBookingEmail.setError("Contact email is required");
            etBookingEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(date)) {
            etTravelDate.setError("Travel date is required");
            etTravelDate.requestFocus();
            return;
        }

        if (!cbBookingTerms.isChecked()) {
            Toast.makeText(this, "Please agree to cancellation policies and terms", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPaymentId = rgPayment.getCheckedRadioButtonId();
        RadioButton rbPayment = findViewById(selectedPaymentId);
        String paymentMethod = rbPayment != null ? rbPayment.getText().toString() : "Credit Card";

        String userId = FirebaseManager.getCurrentUserId();
        Booking booking = new Booking(
                "",
                userId,
                name,
                email,
                selectedPackage != null ? selectedPackage.getPackageId() : "pkg_1",
                selectedPackage != null ? selectedPackage.getPackageName() : "Travel Package",
                date,
                selectedTravelerCount,
                estimatedTotal,
                paymentMethod,
                "Confirmed",
                System.currentTimeMillis()
        );

        FirebaseManager.createBooking(booking, success -> {
            Toast.makeText(BookingActivity.this, "Booking Confirmed Successfully!", Toast.LENGTH_LONG).show();
            startActivity(new Intent(BookingActivity.this, MyTripsActivity.class));
            finishAffinity();
        });
    }
}
