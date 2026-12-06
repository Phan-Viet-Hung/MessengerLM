package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class L8N {
    public static final int[] A00 = {-13947596, -15527149};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    public static final Drawable A00(StoryBackgroundInfo storyBackgroundInfo) {
        GradientDrawable.Orientation orientation;
        if (storyBackgroundInfo == null) {
            return new GradientDrawable(GradientDrawable.Orientation.TL_BR, A00);
        }
        ImmutableList immutableList = storyBackgroundInfo.A00;
        int size = immutableList.size();
        if (size <= 0) {
            throw 001.A0O(0SF.A0j("There should be one or more colors %d [", "]", size));
        }
        if (size == 1) {
            return Fv3.A08(MaterialYouTheme.parseColor(002.A0N("#", immutableList.get(0))));
        }
        ArrayList arrayListA02 = 39B.A02(immutableList);
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA02.add(Integer.valueOf(MaterialYouTheme.parseColor(0SF.A0b("#", (String) it.next()))));
        }
        int[] iArrA1i = QJb.A1i(arrayListA02);
        String strA00 = storyBackgroundInfo.A00();
        csz.A0a(strA00);
        switch (strA00) {
            case "BOTTOM_TOP":
                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                break;
            case "RIGHT_LEFT":
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                break;
            case "LEFT_RIGHT":
                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                break;
            case "BL_TR":
                orientation = GradientDrawable.Orientation.BL_TR;
                break;
            case "BR_TL":
                orientation = GradientDrawable.Orientation.BR_TL;
                break;
            case "TL_BR":
                orientation = GradientDrawable.Orientation.TL_BR;
                break;
            case "TR_BL":
                orientation = GradientDrawable.Orientation.TR_BL;
                break;
            default:
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                break;
        }
        return new GradientDrawable(orientation, iArrA1i);
    }
}
