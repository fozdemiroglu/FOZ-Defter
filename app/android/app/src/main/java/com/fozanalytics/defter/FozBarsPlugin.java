package com.fozanalytics.defter;

import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Durum çubuğu ve sanal tuşların arka planını uygulama temasına uydurur. */
@CapacitorPlugin(name = "FozBars")
public class FozBarsPlugin extends Plugin {

    @PluginMethod
    public void setColor(PluginCall call) {
        final String color = call.getString("color", "#0b0f19");
        final boolean light = Boolean.TRUE.equals(call.getBoolean("light", false));
        getActivity().runOnUiThread(() -> {
            try {
                int c = Color.parseColor(color);
                Window w = getActivity().getWindow();
                View decor = w.getDecorView();
                decor.setBackgroundColor(c);
                View content = decor.findViewById(android.R.id.content);
                if (content != null) content.setBackgroundColor(c);
                WindowInsetsControllerCompat ic = WindowCompat.getInsetsController(w, decor);
                ic.setAppearanceLightStatusBars(light);
                ic.setAppearanceLightNavigationBars(light);
                call.resolve();
            } catch (Exception e) {
                call.reject(String.valueOf(e.getMessage()));
            }
        });
    }
}
