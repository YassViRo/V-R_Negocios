// MainActivity.java
package com.example.negociosvr.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.negociosvr.R;
import com.example.negociosvr.adapter.DashboardCardAdapter;
import com.example.negociosvr.api.ApiClient;
import com.example.negociosvr.api.ApiService;
import com.example.negociosvr.model.ResumenDiaResponse;
import com.example.negociosvr.model.DashboardCardItem;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private DashboardCardAdapter adapter;
    private List<DashboardCardItem> cardList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);

        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerViewDashboard);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DashboardCardAdapter(cardList);
        recyclerView.setAdapter(adapter);

        cargarResumenDia();
    }

    private void cargarResumenDia() {
        progressBar.setVisibility(View.VISIBLE);
        cardList.clear();

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<ResumenDiaResponse> call = apiService.getResumenDia();

        call.enqueue(new Callback<ResumenDiaResponse>() {
            @Override
            public void onResponse(Call<ResumenDiaResponse> call, Response<ResumenDiaResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    ResumenDiaResponse data = response.body();

                    String ventasValor = "S/ " + String.format("%.2f", data.getVentas_total());
                    String ventasDetalle = data.getVentas_cantidad() > 0 ? data.getVentas_cantidad() + " transacciones" : "No hay ventas";
                    cardList.add(new DashboardCardItem("Ventas del Día", ventasValor, ventasDetalle));

                    String productoNombre = (data.getProducto_estrella() != null && !data.getProducto_estrella().isEmpty()) ? data.getProducto_estrella() : "No hay productos hoy";
                    String productoDetalle = data.getProducto_estrella_cantidad() > 0 ? data.getProducto_estrella_cantidad() + " veces vendido" : "Ninguna venta";
                    cardList.add(new DashboardCardItem("Producto Estrella", productoNombre, productoDetalle));

                    String servicioNombre = (data.getServicio_estrella() != null && !data.getServicio_estrella().isEmpty()) ? data.getServicio_estrella() : "No hay servicios hoy";
                    String servicioDetalle = data.getServicio_estrella_cantidad() > 0 ? data.getServicio_estrella_cantidad() + " veces realizado" : "Ninguno realizado";
                    cardList.add(new DashboardCardItem("Servicio más Solicitado", servicioNombre, servicioDetalle));

                    String consumosValor = "S/ " + String.format("%.2f", data.getMis_consumos_monto());
                    String consumosDetalle = data.getMis_consumos_cantidad() > 0 ? data.getMis_consumos_cantidad() + " consumos" : "Sin consumos pendientes";
                    cardList.add(new DashboardCardItem("Mis Consumos Pendientes", consumosValor, consumosDetalle));

                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(MainActivity.this, "Error al obtener los datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResumenDiaResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_maestra, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_logout) {
            new AlertDialog.Builder(this)
                    .setTitle("Cerrar sesión")
                    .setMessage("¿Estás seguro de que deseas cerrar sesión?")
                    .setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            startActivity(new Intent(MainActivity.this, LoginActivity.class));
                            finish();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}