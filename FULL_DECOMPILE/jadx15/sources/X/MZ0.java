package X;

import com.meta.metaai.dropin.repository.DropInRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ0 {
    public DropInRepository A00;
    public C5318MmN A01;
    public EditCanvasMediaParams A02;
    public C5081Mge A03;
    public MEmuProfileManager A04;
    public MOI A05;
    public String A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public 5zU A0A;
    public 5Jf A0B;
    public Yoq A0C;

    public static final void A00(MZ0 mz0) {
        Object value;
        DropInRepository dropInRepository = mz0.A00;
        if (dropInRepository != null) {
            Yoq yoq = mz0.A0C;
            String str = AbstractC1600L6t.A0n(yoq).A0F;
            if (str != null) {
                String str2 = AbstractC1600L6t.A0n(yoq).A0B;
                mz0.A07 = str;
                do {
                    value = yoq.getValue();
                } while (!yoq.AYl(value, C5344Mmo.A00(null, C3929M4u.A00, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -8388609, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                C5318MmN c5318MmN = mz0.A01;
                if (c5318MmN != null) {
                    C5318MmN.A01(c5318MmN);
                    C5318MmN.A04(c5318MmN, "drop_in_generation_start");
                }
                5Jf r0 = mz0.A0B;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                mz0.A0B = 1G9.A05(new NHe(dropInRepository, mz0, str, str2, null, 8), mz0.A0A);
            }
        }
    }
}
