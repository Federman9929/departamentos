package com.example.departamentos;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ── Layout raíz ─────────────────────────────────────────────────────
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#F4F6FA"));

        // ── Encabezado ───────────────────────────────────────────────────────
        TextView titulo = new TextView(this);
        titulo.setText("Departamentos de Colombia");
        titulo.setTextSize(20f);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setTextColor(Color.parseColor("#1A237E"));
        titulo.setBackgroundColor(Color.parseColor("#FFFFFF"));
        titulo.setPadding(32, 40, 32, 32);
        titulo.setShadowLayer(2f, 0f, 1f, Color.parseColor("#22000000"));
        root.addView(titulo);

        // ── ListView ─────────────────────────────────────────────────────────
        ListView listView = new ListView(this);
        listView.setDivider(null);
        listView.setDividerHeight(0);

        listView.setAdapter(new DepartamentoAdapter(this, getDepartamentos()));
        root.addView(listView);

        setContentView(root);
    }

    // ════════════════════════════════════════════════════════════════════════
    // Adaptador personalizado (clase interna estática)
    // ════════════════════════════════════════════════════════════════════════
    private static class DepartamentoAdapter extends ArrayAdapter<Departamento> {

        DepartamentoAdapter(Context ctx, List<Departamento> lista) {
            super(ctx, 0, lista);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            // ViewHolder manual para reusar vistas
            ViewHolder vh;
            if (convertView == null) {
                vh = new ViewHolder();

                // Tarjeta contenedora
                LinearLayout card = new LinearLayout(getContext());
                card.setOrientation(LinearLayout.VERTICAL);
                card.setBackgroundColor(Color.WHITE);
                card.setPadding(28, 20, 28, 20);

                // Borde izquierdo decorativo
                LinearLayout row = new LinearLayout(getContext());
                row.setOrientation(LinearLayout.HORIZONTAL);

                View accent = new View(getContext());
                accent.setBackgroundColor(Color.parseColor("#3949AB"));
                LinearLayout.LayoutParams accentParams =
                        new LinearLayout.LayoutParams(8, ViewGroup.LayoutParams.MATCH_PARENT);
                accentParams.setMargins(0, 0, 20, 0);
                accent.setLayoutParams(accentParams);

                LinearLayout textBlock = new LinearLayout(getContext());
                textBlock.setOrientation(LinearLayout.VERTICAL);
                textBlock.setLayoutParams(
                        new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

                vh.tvNombre    = new TextView(getContext());
                vh.tvNombre.setTextSize(16f);
                vh.tvNombre.setTypeface(null, Typeface.BOLD);
                vh.tvNombre.setTextColor(Color.parseColor("#1A237E"));

                vh.tvCapital   = new TextView(getContext());
                vh.tvCapital.setTextSize(13f);
                vh.tvCapital.setTextColor(Color.parseColor("#546E7A"));
                vh.tvCapital.setPadding(0, 4, 0, 0);

                vh.tvPoblacion = new TextView(getContext());
                vh.tvPoblacion.setTextSize(13f);
                vh.tvPoblacion.setTextColor(Color.parseColor("#3949AB"));
                vh.tvPoblacion.setTypeface(null, Typeface.ITALIC);
                vh.tvPoblacion.setPadding(0, 2, 0, 0);

                textBlock.addView(vh.tvNombre);
                textBlock.addView(vh.tvCapital);
                textBlock.addView(vh.tvPoblacion);

                row.addView(accent);
                row.addView(textBlock);
                card.addView(row);

                // Separador inferior
                View divider = new View(getContext());
                divider.setBackgroundColor(Color.parseColor("#E8EAF6"));
                LinearLayout.LayoutParams divParams =
                        new LinearLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT, 1);
                divParams.setMargins(0, 16, 0, 0);
                divider.setLayoutParams(divParams);
                card.addView(divider);

                // Margen externo entre tarjetas
                LinearLayout.LayoutParams cardParams =
                        new LinearLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT);
                cardParams.setMargins(20, 10, 20, 0);
                convertView = card;
                convertView.setLayoutParams(cardParams);
                convertView.setTag(vh);
            } else {
                vh = (ViewHolder) convertView.getTag();
            }

            // Datos
            Departamento d = getItem(position);
            if (d != null) {
                vh.tvNombre.setText(d.getNombre());
                vh.tvCapital.setText("Capital: " + d.getCapital());
                vh.tvPoblacion.setText("Población: " + d.getPoblacionFormateada() + " hab.");
            }
            return convertView;
        }

        private static class ViewHolder {
            TextView tvNombre, tvCapital, tvPoblacion;
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Datos de los 32 departamentos de Colombia
    // ════════════════════════════════════════════════════════════════════════
    private List<Departamento> getDepartamentos() {
        List<Departamento> lista = new ArrayList<>();

        lista.add(new Departamento("Amazonas",           "Leticia",           76243));
        lista.add(new Departamento("Antioquia",          "Medellín",          6614932));
        lista.add(new Departamento("Arauca",             "Arauca",            262315));
        lista.add(new Departamento("Atlántico",          "Barranquilla",      2535517));
        lista.add(new Departamento("Bolívar",            "Cartagena",         2077348));
        lista.add(new Departamento("Boyacá",             "Tunja",             1135698));
        lista.add(new Departamento("Caldas",             "Manizales",         998255));
        lista.add(new Departamento("Caquetá",            "Florencia",         401089));
        lista.add(new Departamento("Casanare",           "Yopal",             358552));
        lista.add(new Departamento("Cauca",              "Popayán",           1395588));
        lista.add(new Departamento("Cesar",              "Valledupar",        1001996));
        lista.add(new Departamento("Chocó",              "Quibdó",            520668));
        lista.add(new Departamento("Córdoba",            "Montería",          1717169));
        lista.add(new Departamento("Cundinamarca",       "Bogotá D.C.",       3006941));
        lista.add(new Departamento("Guainía",            "Inírida",           44431));
        lista.add(new Departamento("Guaviare",           "San José del Guaviare", 114169));
        lista.add(new Departamento("Huila",              "Neiva",             1096007));
        lista.add(new Departamento("La Guajira",         "Riohacha",          880560));
        lista.add(new Departamento("Magdalena",          "Santa Marta",       1263788));
        lista.add(new Departamento("Meta",               "Villavicencio",     903060));
        lista.add(new Departamento("Nariño",             "Pasto",             1630592));
        lista.add(new Departamento("Norte de Santander", "Cúcuta",            1436274));
        lista.add(new Departamento("Putumayo",           "Mocoa",             348182));
        lista.add(new Departamento("Quindío",            "Armenia",           539552));
        lista.add(new Departamento("Risaralda",          "Pereira",           951945));
        lista.add(new Departamento("San Andrés y Prov.", "San Andrés",        79076));
        lista.add(new Departamento("Santander",          "Bucaramanga",       2051226));
        lista.add(new Departamento("Sucre",              "Sincelejo",         772694));
        lista.add(new Departamento("Tolima",             "Ibagué",            1228763));
        lista.add(new Departamento("Valle del Cauca",    "Cali",              4566372));
        lista.add(new Departamento("Vaupés",             "Mitú",              44285));
        lista.add(new Departamento("Vichada",            "Puerto Carreño",    74025));

        return lista;
    }
}