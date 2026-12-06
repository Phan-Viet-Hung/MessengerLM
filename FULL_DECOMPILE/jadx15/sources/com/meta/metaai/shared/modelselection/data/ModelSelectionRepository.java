package com.meta.metaai.shared.modelselection.data;

import X.04M;
import X.0Up;
import X.0sS;
import X.18k;
import X.1B2;
import X.1HI;
import X.1Xx;
import X.1dJ;
import X.39B;
import X.4OV;
import X.4gn;
import X.5Bx;
import X.5tF;
import X.7HS;
import X.8Jm;
import X.AbstractC1600L6t;
import X.C4815Mc7;
import X.C6436NGe;
import X.C6607NOe;
import X.EnumC4210MGc;
import X.FWa;
import X.InterfaceC6707NSb;
import X.InterfaceC6832NXb;
import X.InterfaceC6951Nag;
import X.M4F;
import X.MM3;
import X.QJa;
import X.afs;
import X.csz;
import android.app.Application;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ModelSelectionRepository {
    public final long A00;
    public final MM3 A01;
    public final ModelSelectionRemoteDataSource A02;
    public final List A03;

    public ModelSelectionRepository(InterfaceC6707NSb interfaceC6707NSb, List list) {
        csz.A0o(interfaceC6707NSb);
        csz.A0f(list);
        5tF r0 = 1dJ.A00(interfaceC6707NSb);
        ModelSelectionRemoteDataSource modelSelectionRemoteDataSource = new ModelSelectionRemoteDataSource();
        modelSelectionRemoteDataSource.A01 = interfaceC6707NSb;
        modelSelectionRemoteDataSource.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MM3 mm3 = new MM3();
        mm3.A00 = interfaceC6707NSb;
        mm3.A01 = 4gn.A00(C6607NOe.A02(48), 4OV.A03);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        long jA0J = 18k.A0J(1B2.A06(), 72624319268128866L) * 1000;
        this.A02 = modelSelectionRemoteDataSource;
        this.A03 = list;
        this.A01 = mm3;
        this.A00 = jA0J;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 7HS A00(EnumC4210MGc enumC4210MGc) throws 0Up {
        int iOrdinal = enumC4210MGc.ordinal();
        if (iOrdinal == 0) {
            return 7HS.A1H;
        }
        if (iOrdinal == 1) {
            return 7HS.A2M;
        }
        if (iOrdinal == 2) {
            return 7HS.A2K;
        }
        if (iOrdinal == 3) {
            return 7HS.A1U;
        }
        throw 18k.A1A();
    }

    public static final List A01(Application application) {
        csz.A0q(application, 0);
        EnumC4210MGc enumC4210MGc = EnumC4210MGc.FAST;
        C4815Mc7 c4815Mc7 = new C4815Mc7(A00(enumC4210MGc), enumC4210MGc, application.getString(2132029610), application.getString(2132029609), 0L, false);
        EnumC4210MGc enumC4210MGc2 = EnumC4210MGc.THINKING;
        return Arrays.asList(c4815Mc7, new C4815Mc7(A00(enumC4210MGc2), enumC4210MGc2, application.getString(2132029612), application.getString(2132029611), 1L, false));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public final Object A02(5Bx r15) throws 0Up {
        boolean z;
        C6436NGe c6436NGeA00;
        Function1 function1 = null;
        if (r15 instanceof C6436NGe) {
            z = ((C6436NGe) r15).$t == 19;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r15;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r15, 19);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r15, 19);
        }
        Object objA00 = c6436NGeA00.A02;
        1HI r1 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            ModelSelectionRemoteDataSource modelSelectionRemoteDataSource = this.A02;
            c6436NGeA00.A01 = null;
            c6436NGeA00.A00 = 1;
            objA00 = modelSelectionRemoteDataSource.A00(c6436NGeA00);
            if (objA00 == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            function1 = (Function1) c6436NGeA00.A01;
            04M.A01(objA00);
        }
        8Jm r4 = (afs) objA00;
        if (r4 instanceof 8Jm) {
            ImmutableList<InterfaceC6951Nag> immutableListDfO = ((InterfaceC6832NXb) r4.A00).DfO();
            ArrayList<C4815Mc7> arrayListA02 = 39B.A02(immutableListDfO);
            for (InterfaceC6951Nag interfaceC6951Nag : immutableListDfO) {
                EnumC4210MGc enumC4210MGcA00 = EnumC4210MGc.A00(String.valueOf(interfaceC6951Nag.DMf()));
                String strCIs = interfaceC6951Nag.CIs();
                long j = strCIs != null ? Long.parseLong(strCIs) : 0L;
                boolean zDy5 = interfaceC6951Nag.Dy5();
                String strDJW = interfaceC6951Nag.DJW();
                if (strDJW == null) {
                    strDJW = "";
                }
                String strDBP = interfaceC6951Nag.DBP();
                if (strDBP == null) {
                    strDBP = "";
                }
                arrayListA02.add(new C4815Mc7(A00(enumC4210MGcA00), enumC4210MGcA00, strDJW, strDBP, j, zDy5));
            }
            MM3 mm3 = this.A01;
            try {
                ArrayList arrayListA03 = 39B.A02(arrayListA02);
                for (C4815Mc7 c4815Mc7 : arrayListA02) {
                    csz.A0n(c4815Mc7);
                    long j2 = c4815Mc7.A00;
                    String str = c4815Mc7.A02.value;
                    boolean z2 = c4815Mc7.A05;
                    String str2 = c4815Mc7.A04;
                    String str3 = c4815Mc7.A03;
                    csz.A0q(str, 1);
                    CachedMetaAIMode cachedMetaAIMode = new CachedMetaAIMode();
                    cachedMetaAIMode.A00 = j2;
                    cachedMetaAIMode.A03 = str;
                    cachedMetaAIMode.A04 = z2;
                    cachedMetaAIMode.A02 = str2;
                    cachedMetaAIMode.A01 = str3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA03.add(cachedMetaAIMode);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                CachedModesData cachedModesData = new CachedModesData();
                cachedModesData.A01 = arrayListA03;
                cachedModesData.A00 = jCurrentTimeMillis;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1Xx.A04(mm3.A00, "mai_model_selection_modes", mm3.A01.A02(cachedModesData, FWa.A00));
            } catch (Exception e) {
                0sS.A0I("ModelSelectionLocalDS", "Failed to save modes to preferences", e);
            }
            if (function1 != null) {
                function1.invoke(arrayListA02);
            }
            r4 = AbstractC1600L6t.A0e(arrayListA02);
        } else if (!(r4 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r4 instanceof 8Jm) {
            return r4.A00;
        }
        if (r4 instanceof M4F) {
            return QJa.A00;
        }
        throw 18k.A1A();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    public final Object A03(5Bx r8) {
        C6436NGe c6436NGeA00;
        if (r8 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r8;
            if (c6436NGeA00.$t == 20) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r8, 20);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r8, 20);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r8, 20);
        }
        Object obj = c6436NGeA00.A02;
        1HI r5 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            CachedModesData cachedModesDataA00 = this.A01.A00();
            if (cachedModesDataA00 == null || cachedModesDataA00.A01.isEmpty()) {
                C6436NGe.A02(c6436NGeA00);
                if (A02(c6436NGeA00) == r5) {
                    return r5;
                }
            } else {
                if (System.currentTimeMillis() - cachedModesDataA00.A00 >= this.A00) {
                    C6436NGe.A02(c6436NGeA00);
                    if (A02(c6436NGeA00) == r5) {
                        return r5;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    public final List A04() {
        List<CachedMetaAIMode> list;
        CachedModesData cachedModesDataA00 = this.A01.A00();
        if (cachedModesDataA00 == null || (list = cachedModesDataA00.A01) == null) {
            list = QJa.A00;
        }
        ArrayList arrayListA02 = 39B.A02(list);
        for (CachedMetaAIMode cachedMetaAIMode : list) {
            csz.A0n(cachedMetaAIMode);
            EnumC4210MGc enumC4210MGcA00 = EnumC4210MGc.A00(cachedMetaAIMode.A03);
            arrayListA02.add(new C4815Mc7(A00(enumC4210MGcA00), enumC4210MGcA00, cachedMetaAIMode.A02, cachedMetaAIMode.A01, cachedMetaAIMode.A00, cachedMetaAIMode.A04));
        }
        return arrayListA02;
    }
}
