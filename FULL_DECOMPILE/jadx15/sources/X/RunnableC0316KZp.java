package X;

import com.facebook.messaging.wellbeing.spectra.activity.SpectraCreationActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.KZp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0316KZp implements Runnable {
    public static final String __redex_internal_original_name = "SpectraCreationActivity$onActivityCreate$2$onFragmentDetached$2";
    public final /* synthetic */ SpectraCreationActivity A00;

    public RunnableC0316KZp(SpectraCreationActivity spectraCreationActivity) {
        this.A00 = spectraCreationActivity;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // java.lang.Runnable
    public final void run() {
        SpectraCreationActivity spectraCreationActivity = this.A00;
        List listA1B = HqC.A1B(spectraCreationActivity.DCY());
        if (!(listA1B instanceof Collection) || !listA1B.isEmpty()) {
            Iterator it = listA1B.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof Vjg) {
                }
            }
            if (!spectraCreationActivity.isFinishing()) {
                spectraCreationActivity.finish();
            }
        } else if (!spectraCreationActivity.isFinishing()) {
            spectraCreationActivity.finish();
        }
        spectraCreationActivity.A01 = null;
    }
}
