package X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6U extends AbstractC1742LCp {
    public int A00;
    public Application A01;
    public EnumC4235MHk A02;
    public InterfaceC6707NSb A03;
    public MEmuDataRepository A04;
    public anl A05;
    public C5316MmJ A06;
    public C4801Mbs A07;
    public MEmuNetworkService A08;
    public C4696Ma3 A09;
    public C5177MiI A0A;
    public ImagineMEmuParams A0B;
    public String A0C;
    public String A0D;
    public 0V3 A0E;
    public Yod A0F;
    public 5Jf A0G;
    public 5Jf A0H;
    public 5Jf A0I;
    public 5Jf A0J;
    public 5Jf A0K;
    public 5Jf A0L;
    public Yoq A0M;
    public Yoq A0N;
    public Yoq A0O;
    public Yoq A0P;
    public Yoq A0Q;
    public Fuk A0R;
    public Fuk A0S;
    public Fuk A0T;
    public Fuk A0U;
    public Fuk A0V;
    public Fuk A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public 5Jf A0b;
    public 5Jf A0c;

    public static final void A01(M6U m6u) {
        Object value;
        C5151Mhq c5151Mhq;
        Yoq yoq = ((AbstractC1742LCp) m6u).A02;
        while (!yoq.AYl(yoq.getValue(), MCL.VOICE_CLONING_ERROR)) {
        }
        Yoq yoq2 = m6u.A0Q;
        do {
            value = yoq2.getValue();
            c5151Mhq = (C5151Mhq) value;
        } while (!yoq2.AYl(value, C5151Mhq.A00(c5151Mhq.A00, c5151Mhq.A01, c5151Mhq.A02, c5151Mhq.A03, true, false, false, c5151Mhq.A04)));
        C5316MmJ.A02(m6u.A06, m6u, null);
        Yoq yoq3 = m6u.A0M;
        while (!yoq3.AYl(yoq3.getValue(), C5102Mh2.A00)) {
        }
        NIE.A07(m6u, ViewModelKt.getViewModelScope(m6u), 92);
    }

    public static final void A02(M6U m6u) {
        Object value;
        C5151Mhq c5151Mhq;
        Mm8.A02(EnumC4244MHt.A0L, ((AbstractC1742LCp) m6u).A00);
        Yoq yoq = ((AbstractC1742LCp) m6u).A02;
        while (!yoq.AYl(yoq.getValue(), MCL.VOICE_CLONING_ERROR)) {
        }
        Yoq yoq2 = m6u.A0Q;
        do {
            value = yoq2.getValue();
            c5151Mhq = (C5151Mhq) value;
        } while (!yoq2.AYl(value, C5151Mhq.A00(c5151Mhq.A00, c5151Mhq.A01, c5151Mhq.A02, c5151Mhq.A03, true, false, false, c5151Mhq.A04)));
    }

    public static final void A03(M6U m6u) {
        boolean zA1W = 001.A1W(m6u.A0B.A05, 0Rv.A0j);
        C5177MiI c5177MiI = m6u.A0A;
        if (c5177MiI == null) {
            csz.A0x("navigationManager");
            throw 0S4.createAndThrow();
        }
        NRR nrr = c5177MiI.A00;
        if ((nrr instanceof C6151N3z) || ((nrr instanceof C6149N3x) && zA1W)) {
            c5177MiI.A03(C6147N3v.A00);
        } else if (!(nrr instanceof C6148N3w)) {
            A06(m6u, null);
        } else {
            while (!AbstractC1602L6v.A1b(m6u.A0P, false)) {
            }
        }
    }

    public static final void A04(M6U m6u) {
        0V3 r1 = m6u.A0E;
        if (r1.isInitialized() && ((b9B) r1.getValue()).A01) {
            ((b9B) r1.getValue()).A02();
        }
        5Jf r0 = m6u.A0c;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r2 = m6u.A0K;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
    }

    public static final void A05(M6U m6u) {
        if (m6u.A06.A04.isEmpty() || m6u.A06.A05) {
            5Jf r0 = m6u.A0I;
            if (r0 != null && r0.Dta()) {
                return;
            }
        } else {
            5Jf r1 = m6u.A0I;
            if (r1 != null) {
                r1.AUe((CancellationException) null);
            }
        }
        if (A07(m6u)) {
            A03(m6u);
            return;
        }
        if (m6u.A0Z || m6u.A0B.A05 == 0Rv.A0j || m6u.A06.A00.A00 != null) {
            m6u.A0I = 1G9.A04(1GE.A00, new NIC(m6u, null, 62), ViewModelKt.getViewModelScope(m6u));
        } else {
            NIF.A06(m6u, 1vc.A00, AbstractC1600L6t.A15(m6u), 4);
        }
    }

    public static final void A06(M6U m6u, Long l) {
        5Bx r3 = Fv6.A16(m6u.A0b);
        A04(m6u);
        if (l != null) {
            m6u.A0b = 1G9.A04(1GE.A00, NIA.A01(l, m6u, r3, 79), ViewModelKt.getViewModelScope(m6u));
            return;
        }
        C5177MiI c5177MiI = m6u.A0A;
        if (c5177MiI == null) {
            AbstractC1600L6t.A1F();
            throw 0S4.createAndThrow();
        }
        c5177MiI.A02(m6u.A05);
    }

    public static final boolean A07(M6U m6u) {
        C5316MmJ c5316MmJ = m6u.A06;
        if (!c5316MmJ.A06) {
            return false;
        }
        String str = c5316MmJ.A03;
        if (str == null || QJX.A19(str)) {
            return (m6u.A06.A04.isEmpty() || m6u.A06.A05) && m6u.A0B.A05 != 0Rv.A0j;
        }
        return false;
    }

    public final void A0H() {
        Object value;
        C5151Mhq c5151Mhq;
        Yoq yoq = this.A0Q;
        do {
            value = yoq.getValue();
            c5151Mhq = (C5151Mhq) value;
        } while (!yoq.AYl(value, C5151Mhq.A00(c5151Mhq.A00, c5151Mhq.A01, c5151Mhq.A02, c5151Mhq.A03, false, true, c5151Mhq.A05, false)));
        ((b9B) this.A0E.getValue()).A01();
        5Jf r0 = this.A0c;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5zU viewModelScope = ViewModelKt.getViewModelScope(this);
        NIF nif = new NIF(this, null, 3);
        1Eu r3 = 1Eu.A00;
        this.A0c = 1G9.A04(r3, nif, viewModelScope);
        5Jf r1 = this.A0K;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A0K = 1G9.A04(r3, new Fay(this, (5Bx) null, 6), ViewModelKt.getViewModelScope(this));
        Mm8.A02(EnumC4244MHt.A15, super.A00);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A0I(EnumC4147MDq enumC4147MDq) throws 0Up {
        EnumC4244MHt enumC4244MHt;
        List list;
        anl anlVar = this.A05;
        if (anlVar == null || (list = anlVar.A03) == null || list.size() != 1 || !list.contains(EnumC4147MDq.A04)) {
            if (this.A06.A06) {
                NIA.A02(enumC4147MDq, this, ViewModelKt.getViewModelScope(this), 81);
            }
            Mm8 mm8 = super.A00;
            int iOrdinal = enumC4147MDq.ordinal();
            if (iOrdinal == 0) {
                enumC4244MHt = EnumC4244MHt.A03;
            } else if (iOrdinal == 1) {
                enumC4244MHt = EnumC4244MHt.A05;
            } else if (iOrdinal == 2) {
                enumC4244MHt = EnumC4244MHt.A01;
            } else {
                if (iOrdinal != 3) {
                    throw 18k.A1A();
                }
                enumC4244MHt = EnumC4244MHt.A02;
            }
            Mm8.A02(enumC4244MHt, mm8);
        }
    }

    public void onCleared() {
        Bitmap bitmap;
        5Jf r0 = this.A0I;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = this.A0L;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        5Jf r2 = this.A0c;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
        5Jf r3 = this.A0K;
        if (r3 != null) {
            r3.AUe((CancellationException) null);
        }
        0V3 r4 = this.A0E;
        if (r4.isInitialized()) {
            ((b9B) r4.getValue()).A02();
            ((b9B) r4.getValue()).A00();
        }
        C4753Mb5 c4753Mb5 = this.A06.A00;
        C5120MhK c5120MhK = c4753Mb5.A00;
        if (c5120MhK != null && (bitmap = c5120MhK.A00) != null) {
            bitmap.recycle();
        }
        Iterator it = c4753Mb5.A01.iterator();
        while (it.hasNext()) {
            Bitmap bitmap2 = ((C5120MhK) it.next()).A00;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
        }
    }
}
