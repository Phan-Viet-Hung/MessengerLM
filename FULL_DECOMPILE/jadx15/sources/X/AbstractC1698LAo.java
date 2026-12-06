package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LAo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1698LAo extends SpannableStringBuilder {
    public Drawable A00;
    public View A01;
    public Set A03 = 001.A13();
    public C5397Mnh A02 = new C5397Mnh(this);

    public AbstractC1698LAo() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00() {
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            Function0 function0 = ((LBE) it.next()).A05;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public void A01() {
        for (LBE lbe : this.A03) {
            if (lbe != null) {
                8fL.A01().FSm(lbe.A03);
            }
        }
    }

    public void A02(View view) {
        if (this.A01 != null) {
            this.A01 = null;
        }
        if (this.A00 != null) {
            this.A00 = null;
        }
        this.A01 = view;
        A00();
    }
}
