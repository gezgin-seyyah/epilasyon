package com.guzellik.epilasyon;

import android.content.Context;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebView;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "PrintBridge")
public class PrintPlugin extends Plugin {
    @PluginMethod
    public void print(final PluginCall call) {
        final double w = call.getDouble("w", 58.0);
        final double h = call.getDouble("h", 200.0);
        getActivity().runOnUiThread(() -> {
            try {
                WebView wv = getBridge().getWebView();
                PrintManager pm = (PrintManager) getActivity().getSystemService(Context.PRINT_SERVICE);
                String job = "Epilasyon";
                PrintDocumentAdapter adapter = wv.createPrintDocumentAdapter(job);
                PrintAttributes.MediaSize size = new PrintAttributes.MediaSize(
                        "custom", "Kagit", (int) (w * 39.37), (int) (h * 39.37));
                PrintAttributes attrs = new PrintAttributes.Builder()
                        .setMediaSize(size)
                        .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
                        .build();
                pm.print(job, adapter, attrs);
                call.resolve();
            } catch (Exception e) {
                call.reject(e.getMessage());
            }
        });
    }
}
