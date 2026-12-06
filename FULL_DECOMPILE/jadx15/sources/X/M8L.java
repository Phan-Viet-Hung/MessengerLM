package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8L extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "CanvasCameraRollFragment";
    public C4807Mbz A00;
    public String A01;
    public List A02;
    public List A03;
    public 0A2 A04;
    public final List A05;
    public final 5zU A0B;
    public final 0V3 A06 = C1618L7l.A03(this, 135);
    public final 0V3 A09 = C1618L7l.A03(this, 138);
    public final 0V3 A08 = C1618L7l.A03(this, 137);
    public final 0V3 A0A = C1618L7l.A03(this, 139);
    public final 0V3 A07 = C1618L7l.A03(this, 136);

    public M8L() {
        QJa qJa = QJa.A00;
        this.A03 = qJa;
        this.A02 = qJa;
        this.A05 = 001.A0z();
        1Eg r1 = new 1Eg((5Jf) null);
        3CK r0 = 1EX.A01();
        csz.A0a(r0);
        this.A0B = Dhh.A10(r1, r0);
    }

    public static final void A02(FragmentActivity fragmentActivity, M8L m8l) {
        String str;
        0A2 r5 = m8l.A04;
        if (r5 != null) {
            File fileA00 = au3.A00(fragmentActivity, AbstractC1601L6u.A0o(m8l), "canvas_camera_roll_capture", ".jpg");
            if (fileA00 == null) {
                0sS.A0E(__redex_internal_original_name, "Failed to create camera capture temp file");
                return;
            }
            try {
                String canonicalPath = fileA00.getCanonicalPath();
                csz.A0a(canonicalPath);
                0JW r0 = new 0JW();
                r0.A02 = fileA00;
                Uri uriA00 = r0.A0H().A02().A00(fragmentActivity);
                m8l.A01 = canonicalPath;
                try {
                    r5.A02(uriA00);
                } catch (ActivityNotFoundException e) {
                    e = e;
                    str = "No camera app available to handle capture";
                    0sS.A0H(__redex_internal_original_name, str, e);
                    fileA00.delete();
                    m8l.A01 = null;
                } catch (SecurityException e2) {
                    e = e2;
                    str = "Failed to launch camera";
                    0sS.A0H(__redex_internal_original_name, str, e);
                    fileA00.delete();
                    m8l.A01 = null;
                }
            } catch (IOException | SecurityException e3) {
                0sS.A0H(__redex_internal_original_name, "Failed to share camera capture file", e3);
                fileA00.delete();
            }
        }
    }

    public static final void A03(M8L m8l) {
        List listA1S = QJb.A1S(QJb.A1D(m8l.A05, m8l.A02), 18m.A05(m8l.A06));
        boolean zA1Q = ANS.A1Q(m8l.A03.isEmpty() ? 1 : 0, listA1S.isEmpty() ? 1 : 0);
        m8l.A03 = listA1S;
        if (zA1Q) {
            m8l.A0A(m8l.A0C());
        }
    }

    public static final void A04(M8L m8l, List list) {
        Context context;
        Context applicationContext;
        if (list.isEmpty() || (context = m8l.getContext()) == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        Object value = ((AbstractC1734LCd) m8l).A03.getValue();
        C3966M6k c3966M6k = C3966M6k.A02;
        if (c3966M6k != null) {
            1G9.A07(new NID(applicationContext, value, m8l, c3966M6k, list, null, 9), m8l.A0B);
        }
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        String string;
        List listSingletonList;
        C5341Mml c5341MmlA0v = AbstractC1601L6u.A0v(this);
        0V3 r3 = this.A0A;
        if (18m.A1a(r3)) {
            string = ((C4688MZu) this.A07.getValue()).A01;
            if (string == null) {
                string = "";
            }
        } else {
            string = requireContext().getString(2132029187);
        }
        7HS r7 = (!18m.A1a(r3) || ((C4688MZu) this.A07.getValue()).A01 == null) ? null : 7HS.A0o;
        C1618L7l c1618L7lA04 = 18m.A1a(r3) ? C1618L7l.A04(this, 134) : null;
        long jA07 = 2J6.A07();
        7HS r31 = 7HS.A11;
        MGY mgy = MGY.A2b;
        Integer num = 0Rv.A00;
        C5161Mi0 c5161Mi0 = new C5161Mi0(r31, mgy, null, null, null, MGV.A02, null, num, C6607NOe.A01(), 2132029188);
        MGY mgy2 = MGY.A3K;
        C3916M4g c3916M4g = C3916M4g.A00;
        if (18m.A05(this.A06) > 1) {
            String string2 = requireContext().getString(2132029357);
            7HS r20 = 7HS.A0t;
            boolean zA1Y = ANR.A1Y(this.A03);
            L7H l7hA02 = L7H.A02(this, 88);
            if (!zA1Y) {
                mgy = MGY.A1M;
            }
            listSingletonList = Collections.singletonList(new C4838McU(r20, mgy, zA1Y ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, num, string2, l7hA02, zA1Y));
        } else {
            listSingletonList = QJa.A00;
        }
        return C5341Mml.A00(null, null, null, r7, c5341MmlA0v, c5161Mi0, mgy2, null, string, null, listSingletonList, c1618L7lA04, 268301866, jA07, false, false, true, true, false, false, false);
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-641149623);
        super.onCreate(bundle);
        this.A01 = bundle != null ? bundle.getString("pending_camera_capture_path") : null;
        this.A04 = Dhh.A0V().A0F(new C5471MqQ(this, 0), this, new 0Se());
        05s.A08(1174859645, iA02);
    }

    public void onDestroy() {
        int iA02 = 05s.A02(-1118035210);
        1F0.A05(this.A0B);
        super.onDestroy();
        05s.A08(619430873, iA02);
    }

    public void onResume() {
        int i;
        int iA02 = 05s.A02(397915201);
        super.onResume();
        C4807Mbz c4807Mbz = this.A00;
        if (c4807Mbz == null) {
            i = 430056216;
        } else {
            this.A00 = null;
            if (18m.A05(this.A06) == 1) {
                A04(this, Collections.singletonList(c4807Mbz));
            } else {
                this.A05.add(c4807Mbz);
                A03(this);
            }
            i = -2006996534;
        }
        05s.A08(i, iA02);
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        String str = this.A01;
        if (str != null) {
            bundle.putString("pending_camera_capture_path", str);
        }
    }
}
