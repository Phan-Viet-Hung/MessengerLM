package X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ll5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2943Ll5 extends 1NX {
    public NotesAudienceControlType A00;
    public List A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        r21.A09(1987820591, 0);
        try {
            List listA13 = Fv7.A13(r21, C1664L9f.A03(r21, this, 54), new Object[]{this.A01});
            Iterator it = listA13.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((MLC) it.next()).A02 == this.A00) {
                    break;
                }
                i++;
            }
            r21.A09(1987820592, 0);
            Function1 function1A0r = Fv4.A0r(r21, C6611NOi.A03(this, 63));
            r21.A09(1987820593, 0);
            Function0 function0A11 = Fv3.A11(r21, C6559NMh.A02(this, 107));
            r21.A09(1987820594, 0);
            Function0 function0A12 = Fv3.A11(r21, C6559NMh.A02(this, 106));
            boolean zA1T = 001.A1T(this.A02);
            String strA0I = 2ZT.A0I(r21, 2132038368);
            r21.A09(1987820595, 0);
            List listA14 = Fv7.A13(r21, new NLX(listA13, function0A12, function0A11, function1A0r, strA0I, 4, zA1T), new Object[]{listA13, strA0I, function1A0r, function0A11, function0A12, Boolean.valueOf(zA1T)});
            NotesAudienceControlType notesAudienceControlType = this.A00;
            if (notesAudienceControlType != null && i < 0) {
                return AbstractC1600L6t.A0P();
            }
            MBK mbk = MBK.DEFAULT;
            csz.A0q(listA14, 0);
            C2777LiP c2777LiP = new C2777LiP();
            c2777LiP.A02 = listA14;
            c2777LiP.A01 = notesAudienceControlType;
            c2777LiP.A00 = mbk;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2777LiP;
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
