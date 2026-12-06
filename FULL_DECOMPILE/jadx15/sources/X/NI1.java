package X;

import android.content.Context;
import android.provider.Settings;
import app.hushmessenger.extension.TonePalette;
import com.facebook.android.maps.model.LatLng;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI1 extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI1(Context context, 5Bx r3) {
        super(2, r3);
        this.A07 = context;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        switch (this.$t) {
            case 0:
                NI1 ni1 = new NI1((Context) this.A07, r13);
                ni1.A01 = obj;
                return ni1;
            case TonePalette.NEUTRAL /* 1 */:
                MEmuProfileManager mEmuProfileManager = (MEmuProfileManager) this.A06;
                NI1 ni2 = new NI1((InterfaceC6707NSb) this.A01, (NRE) this.A07, mEmuProfileManager, r13);
                ni2.A02 = obj;
                return ni2;
            default:
                C4331MLc c4331MLc = (C4331MLc) this.A04;
                List list = (List) this.A03;
                List list2 = (List) this.A01;
                NI1 ni3 = new NI1((Context) this.A07, (fqa) this.A02, c4331MLc, (AbstractC4687MZq) this.A06, list, list2, r13);
                ni3.A05 = obj;
                return ni3;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    public final Object invokeSuspend(Object obj) throws 0S4, 0Up {
        5Oq r1;
        EnumC4147MDq enumC4147MDq;
        boolean zA1V;
        Yoq yoq;
        Object value;
        C5129MhT c5129MhT;
        EnumC4147MDq enumC4147MDq2;
        switch (this.$t) {
            case 0:
                5Bi r4 = (5Bi) this.A01;
                1HI r3 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    51b r11 = (51b) 190.A03(98374);
                    Context context = (Context) this.A07;
                    C6571NMt c6571NMtA02 = C6571NMt.A02(context, r4, r11, 32);
                    YtS ytS = new YtS(001.A07(), c6571NMtA02, 2);
                    KVY kvy = new KVY(c6571NMtA02, 6);
                    FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
                    context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, ytS);
                    fbSharedPreferencesA0K.FSJ(kvy, r11.A00);
                    c6571NMtA02.invoke();
                    C6554NMc c6554NMc = new C6554NMc(6, context, kvy, ytS, r11, fbSharedPreferencesA0K);
                    this.A01 = null;
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = null;
                    this.A00 = 1;
                    if (2D9.A00(this, c6554NMc, r4) == r3) {
                        return r3;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                5zU r9 = (5zU) this.A02;
                1HI r5 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(obj);
                    NIF nif = new NIF(this.A07, null, 11);
                    1Eu r6 = 1Eu.A00;
                    7Yu r7 = 1G9.A02(r6, nif, r9);
                    r1 = 1G9.A02(r6, NIA.A01(this.A01, this.A06, null, 86), r9);
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = r1;
                    this.A00 = 1;
                    obj = r7.AQi(this);
                    if (obj != r5) {
                    }
                    return r5;
                }
                if (i2 != 1) {
                    enumC4147MDq = (EnumC4147MDq) this.A05;
                    04M.A01(obj);
                } else {
                    r1 = (5Oq) this.A04;
                    04M.A01(obj);
                }
                zA1V = 001.A1V(obj);
                yoq = ((MEmuProfileManager) this.A06).A03;
                do {
                    value = yoq.getValue();
                    c5129MhT = (C5129MhT) value;
                    if (enumC4147MDq == null) {
                        enumC4147MDq2 = c5129MhT.A00;
                    } else {
                        enumC4147MDq2 = enumC4147MDq;
                    }
                } while (!yoq.AYl(value, C5129MhT.A00(enumC4147MDq2, c5129MhT.A01, c5129MhT.A03, zA1V)));
                EnumC4147MDq enumC4147MDq3 = (EnumC4147MDq) obj;
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A05 = enumC4147MDq3;
                this.A00 = 2;
                Object objAQi = r1.AQi(this);
                if (objAQi != r5) {
                    enumC4147MDq = enumC4147MDq3;
                    obj = objAQi;
                    zA1V = 001.A1V(obj);
                    yoq = ((MEmuProfileManager) this.A06).A03;
                    do {
                        value = yoq.getValue();
                        c5129MhT = (C5129MhT) value;
                        if (enumC4147MDq == null) {
                            enumC4147MDq2 = c5129MhT.A00;
                        } else {
                            enumC4147MDq2 = enumC4147MDq;
                        }
                    } while (!yoq.AYl(value, C5129MhT.A00(enumC4147MDq2, c5129MhT.A01, c5129MhT.A03, zA1V)));
                }
                return r5;
            default:
                5zU r2 = (5zU) this.A05;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                1F0.A06(r2);
                if (((C4331MLc) this.A04).A02.isEmpty()) {
                    List list = (List) this.A03;
                    List list2 = (List) this.A01;
                    fqa fqaVar = (fqa) this.A02;
                    C4331MLc c4331MLc = (C4331MLc) this.A04;
                    int i3 = 0;
                    for (Object obj2 : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C4843Mca c4843Mca = (C4843Mca) obj2;
                        Float f = c4843Mca.A03;
                        double dFloatValue = f != null ? f.floatValue() : 0.0d;
                        Float f2 = c4843Mca.A04;
                        double dFloatValue2 = f2 != null ? f2.floatValue() : 0.0d;
                        eaF eaf = new eaF();
                        eaf.A00 = new LatLng(dFloatValue, dFloatValue2);
                        eaf.A03 = c4843Mca.A0E;
                        eaf.A06 = true;
                        eH6 eh6 = (eH6) list2.get(i3);
                        if (eh6 != null) {
                            eaf.A01 = eh6;
                        }
                        c4331MLc.A02.add(fqaVar.A8c(eaf));
                        i3 = i4;
                    }
                    java.util.Map map = ((C4331MLc) this.A04).A03;
                    if (map != null && !map.isEmpty()) {
                        C4331MLc c4331MLc2 = (C4331MLc) this.A04;
                        1G9.A07(new BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1((Context) this.A07, c4331MLc2, c4331MLc2.A01, (List) this.A03, map, null, c4331MLc2.A02.size(), -1), c4331MLc2.A04);
                    }
                }
                break;
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI1(Context context, fqa fqaVar, C4331MLc c4331MLc, AbstractC4687MZq abstractC4687MZq, List list, List list2, 5Bx r8) {
        super(2, r8);
        this.A04 = c4331MLc;
        this.A03 = list;
        this.A01 = list2;
        this.A02 = fqaVar;
        this.A06 = abstractC4687MZq;
        this.A07 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI1(InterfaceC6707NSb interfaceC6707NSb, NRE nre, MEmuProfileManager mEmuProfileManager, 5Bx r5) {
        super(2, r5);
        this.A06 = mEmuProfileManager;
        this.A07 = nre;
        this.A01 = interfaceC6707NSb;
    }
}
