package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lb6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2383Lb6 extends DataClassSuper {
    public Drawable A00;
    public GradientDrawable A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2383Lb6) {
                C2383Lb6 c2383Lb6 = (C2383Lb6) obj;
                if (!csz.areEqual(this.A01, c2383Lb6.A01) || !csz.areEqual(this.A00, c2383Lb6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }
}
