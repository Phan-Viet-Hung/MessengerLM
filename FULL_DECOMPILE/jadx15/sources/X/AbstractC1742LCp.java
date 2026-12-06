package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.LCp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1742LCp extends AndroidViewModel {
    public final Mm8 A00;
    public final 0V3 A01;
    public final Yoq A02;

    public AbstractC1742LCp(Application application, Mm8 mm8) {
        super(application);
        this.A00 = mm8;
        this.A01 = 0Uz.A00(0Rv.A0C, C6564NMm.A05(38));
        this.A02 = Dhg.A11(MCL.NONE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static void A00(AbstractC4951MeL abstractC4951MeL, 0V3 r2) throws JSONException, 0S4, 0Up {
        ((AbstractC1742LCp) r2.getValue()).A0G(abstractC4951MeL);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public Fuk A08() throws 0S4 {
        C5177MiI c5177MiI;
        if (this instanceof M6U) {
            c5177MiI = ((M6U) this).A0A;
            if (c5177MiI == null) {
                AbstractC1600L6t.A1F();
                throw 0S4.createAndThrow();
            }
        } else {
            c5177MiI = ((M6T) this).A09;
            if (c5177MiI == null) {
                AbstractC1600L6t.A1F();
                throw 0S4.createAndThrow();
            }
        }
        return c5177MiI.A07;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A09() throws 0S4 {
        if (this instanceof M6U) {
            M6U m6u = (M6U) this;
            if (m6u.A02 == null) {
                m6u.A0B();
            }
            Dhh.A1Q(m6u.A0I);
            return;
        }
        M6T m6t = (M6T) this;
        if (m6t.A02 == null) {
            m6t.A0B();
        }
        5Jf r0 = m6t.A0E;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        5Jf r1 = m6t.A0I;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        5Jf r2 = m6t.A0G;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
    }

    public void A0A() {
        Yoq yoq = this instanceof M6U ? ((M6U) this).A0M : ((M6T) this).A0J;
        while (!yoq.AYl(yoq.getValue(), C5100Mh0.A00)) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    public final void A0B() throws 0S4 {
        C5177MiI c5177MiI;
        NRR nrr;
        EnumC4235MHk enumC4235MHk;
        boolean z = this instanceof M6U;
        if (!z) {
            c5177MiI = ((M6T) this).A09;
            if (c5177MiI == null) {
                nrr = C6146N3u.A00;
            }
            if (!(nrr instanceof C6141N3p) || (nrr instanceof C6142N3q)) {
                enumC4235MHk = EnumC4235MHk.DISMISS_CONSENT;
            } else if (nrr instanceof C6143N3r) {
                enumC4235MHk = EnumC4235MHk.DISMISS_CAMERA;
            } else if (nrr instanceof C6151N3z) {
                enumC4235MHk = EnumC4235MHk.DISMISS_UPLOADING;
            } else if (nrr instanceof C6150N3y) {
                enumC4235MHk = EnumC4235MHk.DISMISS_MEMU_PREVIEW;
            } else if (nrr instanceof C6144N3s) {
                enumC4235MHk = EnumC4235MHk.DISMISS_PHOTO_PICKER;
            } else {
                enumC4235MHk = z ? ((M6U) this).A02 : ((M6T) this).A02;
            }
            if (z) {
                ((M6U) this).A02 = enumC4235MHk;
            } else {
                ((M6T) this).A02 = enumC4235MHk;
            }
        }
        c5177MiI = ((M6U) this).A0A;
        if (c5177MiI == null) {
            AbstractC1600L6t.A1F();
            throw 0S4.createAndThrow();
        }
        nrr = c5177MiI.A00;
        if (nrr instanceof C6141N3p) {
            enumC4235MHk = EnumC4235MHk.DISMISS_CONSENT;
        } else {
            enumC4235MHk = EnumC4235MHk.DISMISS_CONSENT;
        }
        if (z) {
            ((M6U) this).A02 = enumC4235MHk;
        } else {
            ((M6T) this).A02 = enumC4235MHk;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x001d A[SYNTHETIC] */
    public final void A0C(C5128MhS c5128MhS) throws JSONException {
        csz.A0q(c5128MhS, 0);
        Yod<anc> yod = c5128MhS.A02;
        if (yod.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        int size = yod.size();
        boolean z = true;
        int i = 0;
        for (anc ancVar : yod) {
            JSONObject jSONObjectA1B = 001.A1B();
            jSONObjectA1B.put("is_similar", ancVar.A02);
            jSONObjectA1B.put("orientation", ancVar.A00);
            jSONObjectA1B.put("similarity_score", ancVar.A03);
            String strA00 = fv3.A00(225);
            EnumC4206MFy enumC4206MFy = ancVar.A01;
            jSONObjectA1B.put(strA00, enumC4206MFy);
            jSONArray.put(jSONObjectA1B);
            boolean zA1W = 001.A1W(enumC4206MFy, EnumC4206MFy.VERIFIED);
            if (z) {
                z = true;
                if (!zA1W) {
                    z = false;
                    if (zA1W) {
                    }
                }
                i++;
            } else {
                z = false;
                if (zA1W) {
                    i++;
                }
            }
        }
        Mm8.A00(z ? EnumC4244MHt.A0O : EnumC4244MHt.A0N, null, null, null, null, null, null, this.A00, null, Integer.valueOf(i), Integer.valueOf(size), null, jSONArray, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A0D(NRQ nrq) throws 0Up {
        Mm8 mm8;
        EnumC4244MHt enumC4244MHt;
        csz.A0q(nrq, 0);
        if (nrq.equals(C6131N3f.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0a;
        } else if (nrq.equals(C6129N3d.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0Y;
        } else if (nrq.equals(C6130N3e.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0Z;
        } else if (nrq.equals(C6128N3c.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0X;
        } else if (nrq.equals(C6132N3g.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0b;
        } else if (nrq.equals(C6135N3j.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0g;
        } else if (nrq.equals(C6133N3h.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0e;
        } else if (nrq.equals(C6134N3i.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0f;
        } else if (nrq.equals(C6136N3k.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0h;
        } else if (nrq.equals(C6140N3o.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0y;
        } else if (nrq.equals(C6137N3l.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0o;
        } else if (nrq.equals(C6138N3m.A00)) {
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0q;
        } else {
            if (!nrq.equals(C6139N3n.A00)) {
                throw 18k.A1A();
            }
            mm8 = this.A00;
            enumC4244MHt = EnumC4244MHt.A0w;
        }
        Mm8.A02(enumC4244MHt, mm8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0E(ImagineMEmuParams imagineMEmuParams) {
        if (!(this instanceof M6U)) {
            M6T m6t = (M6T) this;
            csz.A0n(imagineMEmuParams);
            MEmuDataRepository mEmuDataRepository = m6t.A04;
            mEmuDataRepository.A09(imagineMEmuParams.A0C);
            m6t.A09 = new C5177MiI(m6t.A03, mEmuDataRepository, m6t.A06, imagineMEmuParams);
            m6t.A08 = new C4696Ma3(m6t.A01, imagineMEmuParams, AbstractC1600L6t.A13(m6t, 84));
            m6t.A05 = new C5316MmJ(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
            NIE.A06(m6t, null, NIE.A03(m6t, ViewModelKt.getViewModelScope(m6t), 88), ViewModelKt.getViewModelScope(m6t), 89);
            return;
        }
        M6U m6u = (M6U) this;
        csz.A0n(imagineMEmuParams);
        MEmuDataRepository mEmuDataRepository2 = m6u.A04;
        mEmuDataRepository2.A09(imagineMEmuParams.A0C);
        m6u.A0A = new C5177MiI(m6u.A03, mEmuDataRepository2, m6u.A07, imagineMEmuParams);
        m6u.A09 = new C4696Ma3(m6u.A01, imagineMEmuParams, AbstractC1600L6t.A13(m6u, 85));
        m6u.A06 = new C5316MmJ(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
        5zU viewModelScope = ViewModelKt.getViewModelScope(m6u);
        NIA nia = new NIA(m6u, null, 80);
        1Eu r2 = 1Eu.A00;
        m6u.A0H = 1G9.A04(r2, nia, viewModelScope);
        1G9.A06(r2, new NID(m6u, null), ViewModelKt.getViewModelScope(m6u));
        NIE.A06(m6u, null, r2, ViewModelKt.getViewModelScope(m6u), 104);
        NIF.A06(m6u, r2, ViewModelKt.getViewModelScope(m6u), 0);
        NIF.A06(m6u, r2, ViewModelKt.getViewModelScope(m6u), 1);
    }

    public final void A0F(short s) {
        boolean z = this instanceof M6U;
        this.A00.A07(MHD.FAIL, z ? ((M6U) this).A0a : ((M6T) this).A0O);
        EnumC4235MHk enumC4235MHk = EnumC4235MHk.DISMISS_UPLOAD_FAIL;
        if (z) {
            ((M6U) this).A02 = enumC4235MHk;
        } else {
            ((M6T) this).A02 = enumC4235MHk;
        }
        Yoq yoq = this.A02;
        while (!yoq.AYl(yoq.getValue(), MCL.SHOW_UPLOAD_FAILURE_DIALOG)) {
        }
        AbstractC1600L6t.A0Y(this.A01).markerEnd(164823041, s);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if ((r1.A00 instanceof X.C6144N3s) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0105, code lost:
    
        if (r2.A0Z != false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A0G(X.AbstractC4951MeL r9) throws org.json.JSONException, X.0S4, X.0Up {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1742LCp.A0G(X.MeL):void");
    }
}
