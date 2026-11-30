// SPDX-License-Identifier: GPL-3.0-only
package dev.evoker.homeholdcts;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.color.MaterialColors;

/** Presentation only: no setup commands, preferences writes, trigger or IPC calls. */
final class MaterialPresentation {
    private MaterialPresentation() {}

    static void apply(Activity activity) {
        // Apply the authentic Material 3 Tonal Spot theme overlay for the selected
        // accent color so primaryContainer / secondaryContainer / surfaceContainer
        // follow Google's tonal palette (pastel tone-90 containers in light mode,
        // tone-30 containers in dark mode) instead of dark SchemeContent blobs.
        String accent = ThemeManager.getColor(activity);
        activity.getTheme().applyStyle(accentTheme(accent), true);
        if (ThemeManager.isNight(activity)) {
            activity.getTheme().applyStyle(R.style.ThemeOverlay_MindTrigger_TrueBlack, true);
        }
    }

    private static int accentTheme(String accent) {
        switch (accent) {
            case "purple": return R.style.ThemeOverlay_MindTrigger_Accent_purple;
            case "green": return R.style.ThemeOverlay_MindTrigger_Accent_green;
            case "teal": return R.style.ThemeOverlay_MindTrigger_Accent_teal;
            case "coral": return R.style.ThemeOverlay_MindTrigger_Accent_coral;
            case "sage": return R.style.ThemeOverlay_MindTrigger_Accent_sage;
            case "yellow": return R.style.ThemeOverlay_MindTrigger_Accent_yellow;
            case "orange": return R.style.ThemeOverlay_MindTrigger_Accent_orange;
            case "pink": return R.style.ThemeOverlay_MindTrigger_Accent_pink;
            case "lavender": return R.style.ThemeOverlay_MindTrigger_Accent_lavender;
            default: return R.style.ThemeOverlay_MindTrigger_Accent_blue;
        }
    }

    static int color(Context context, int attribute) {
        return MaterialColors.getColor(context, attribute, "MindTrigger Material 3");
    }

    static MaterialButton button(Context context, String translatedLabel, int styleAttribute) {
        MaterialButton button = new MaterialButton(context, null, styleAttribute);
        button.setText(translatedLabel);
        button.setAllCaps(false);
        float density = context.getResources().getDisplayMetrics().density;
        button.setMinHeight(Math.round(44 * density));
        button.setInsetTop(Math.round(4 * density));
        button.setInsetBottom(Math.round(4 * density));
        return button;
    }

    static void typography(TextView view, float previousSizeSp, int emphasis) {
        int style;
        if (previousSizeSp >= 30) {
            style = com.google.android.material.R.style.TextAppearance_Material3_HeadlineLarge;
        } else if (previousSizeSp >= 26) {
            style = com.google.android.material.R.style.TextAppearance_Material3_HeadlineMedium;
        } else if (previousSizeSp >= 23) {
            style = com.google.android.material.R.style.TextAppearance_Material3_HeadlineSmall;
        } else if (previousSizeSp >= 19) {
            style = com.google.android.material.R.style.TextAppearance_Material3_TitleMedium;
        } else if (emphasis == Typeface.BOLD && previousSizeSp >= 15) {
            style = com.google.android.material.R.style.TextAppearance_Material3_TitleSmall;
        } else if (previousSizeSp >= 14) {
            style = com.google.android.material.R.style.TextAppearance_Material3_BodyMedium;
        } else if (previousSizeSp >= 13) {
            style = com.google.android.material.R.style.TextAppearance_Material3_BodySmall;
        } else {
            style = com.google.android.material.R.style.TextAppearance_Material3_LabelMedium;
        }
        TextViewCompat.setTextAppearance(view, style);
        if (previousSizeSp >= 19 && previousSizeSp < 23) {
            view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17f);
        }
        if (emphasis == Typeface.BOLD) {
            view.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        }
    }
}
