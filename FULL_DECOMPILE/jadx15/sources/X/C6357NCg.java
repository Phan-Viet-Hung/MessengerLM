package X;

import android.R;
import android.app.AlertDialog;
import android.app.Application;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6357NCg implements Sen {
    public final int $t;
    public final Object A00;

    public C6357NCg(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:114:0x023d  */
    /* JADX WARN: Code duplicated, block: B:212:0x041d  */
    /* JADX WARN: Code duplicated, block: B:222:0x043e  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:307:0x0705  */
    /* JADX WARN: Code duplicated, block: B:317:0x0726  */
    /* JADX WARN: Code duplicated, block: B:324:0x074d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:557:0x0cd2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:558:0x0cd4  */
    /* JADX WARN: Code duplicated, block: B:562:0x0cfb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:563:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:565:0x0d17  */
    /* JADX WARN: Code duplicated, block: B:566:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:757:0x1251  */
    /* JADX WARN: Code duplicated, block: B:759:0x1254 A[PHI: r8
      0x1254: PHI (r8v12 boolean) = (r8v3 boolean), (r8v13 boolean) binds: [B:758:0x1252, B:756:0x124f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:775:0x12ac  */
    /* JADX WARN: Code duplicated, block: B:778:0x12c0  */
    /* JADX WARN: Code duplicated, block: B:781:0x12d9  */
    /* JADX WARN: Code duplicated, block: B:782:0x12e2  */
    /* JADX WARN: Code duplicated, block: B:794:0x1325 A[LOOP:23: B:793:0x1323->B:794:0x1325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:797:0x133d A[LOOP:24: B:796:0x133b->B:797:0x133d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:800:0x134d  */
    /* JADX WARN: Code duplicated, block: B:810:0x1372  */
    /* JADX WARN: Code duplicated, block: B:812:0x1375 A[PHI: r8
      0x1375: PHI (r8v7 boolean) = (r8v5 boolean), (r8v8 boolean) binds: [B:811:0x1373, B:809:0x1370] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:956:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f1  */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r43) throws JSONException, 0S4, 0Up, IOException {
        String string;
        View view;
        Yoq yoq;
        Object obj2;
        LDM ldm;
        Yoq yoq2;
        MCO mco;
        boolean z;
        boolean z2;
        MJL mjl;
        1wq r9;
        Integer num;
        int i;
        Reader inputStreamReader;
        JSONArray jSONArray;
        int length;
        long[] jArr;
        int i2;
        int i3;
        JSONArray jSONArray2;
        int length2;
        int[] iArr;
        VibrationEffect vibrationEffectCreateWaveform;
        C3903M3t c3903M3t;
        TopicSubscriptionsViewModel topicSubscriptionsViewModel;
        LDB ldb;
        AlertDialog alertDialogCreate;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        LDC ldc;
        AlertDialog alertDialogCreate2;
        InterfaceC6695NRp interfaceC6695NRp;
        Context contextRequireContext;
        TaskViewModel taskViewModelA0w;
        View viewRequireView;
        C6609NOg c6609NOgA01;
        int i4;
        C6562NMk c6562NMkA04;
        String str;
        AbstractC3907M3x abstractC3907M3xA01;
        boolean z3;
        boolean z4;
        C6024MzY c6024MzYA0J;
        C6024MzY c6024MzYA0J2;
        T1n t1n;
        U9o u9o;
        Object value;
        C5331Mmb c5331Mmb;
        C5130MhU c5130MhU;
        ArrayList arrayListA02;
        ArrayList arrayListA0z;
        C4358MMi c4358MMi;
        M45 m45;
        0V3 r0;
        InterfaceC6683NRd c6160N4o;
        M40 m40;
        AlertDialog alertDialogA00;
        fum fumVar;
        Boolean boolA0M;
        int i5;
        Object value2;
        C5142Mhh c5142Mhh;
        M79 m79;
        M79 m710;
        C5143Mhi c5143Mhi;
        String str2;
        String str3;
        String message;
        short s;
        Object value3;
        C5142Mhh c5142Mhh2;
        M7A m7a;
        AlertDialog alertDialogA01;
        InterfaceC6689NRj interfaceC6689NRj;
        C5088Mgn c5088Mgn;
        View view2;
        Function0 function0A03;
        Function0 function0A04;
        Function0 function0A05;
        Function0 function0A06;
        boolean z5;
        NGb nGb;
        Object obj3;
        1HI r6;
        Object objA00;
        Object value4;
        C5141Mhg c5141Mhg;
        C6156N4j c6156N4j;
        Object value5;
        C5141Mhg c5141Mhg2;
        C6155N4i c6155N4i;
        View viewCJm;
        Object value6;
        C5341Mml c5341Mml;
        Resources resourcesA0A;
        int i6;
        String string2;
        List listSingletonList;
        Integer num2;
        String strA0i;
        String string3;
        boolean z6;
        int i7;
        boolean z7;
        NGb nGb2;
        String string4;
        NX9 nx9DSD;
        ImagineVideoGeneration imagineVideoGenerationA00;
        Object n4x;
        View view3;
        Context context;
        Object value7;
        Object value8;
        C5344Mmo c5344Mmo;
        List list;
        String str4;
        EnumC4208MGa enumC4208MGa;
        Object value9;
        Object value10;
        Object value11;
        C5344Mmo c5344Mmo2;
        List list2;
        String str5;
        EnumC4208MGa enumC4208MGa2;
        boolean z8;
        NGb nGb3;
        Object obj4;
        List listA08;
        ArrayList arrayListA03;
        Iterator it;
        InterfaceC6822NWr interfaceC6822NWrALG;
        ImmutableList immutableListDO3;
        InterfaceC6823NWs interfaceC6823NWsDcx;
        boolean z9;
        NGb nGb4;
        Object obj5;
        63B r1;
        NWD nwd;
        InterfaceC6877NYu interfaceC6877NYuDch;
        ArrayList arrayListA0z2;
        MBZ mbzValueOf;
        ImmutableList immutableListBZF;
        Object value12;
        C5151Mhq c5151Mhq;
        switch (this.$t) {
            case 0:
                if (obj != MCL.NONE) {
                    Yoq yoq3 = ((M6U) this.A00).A0P;
                    if (Dhi.A1Y(yoq3)) {
                        while (!yoq3.AYl(yoq3.getValue(), 001.A0L())) {
                        }
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                List list3 = (List) obj;
                Yoq yoq4 = ((M6U) this.A00).A0Q;
                do {
                    value12 = yoq4.getValue();
                    c5151Mhq = (C5151Mhq) value12;
                } while (!yoq4.AYl(value12, C5151Mhq.A00(c5151Mhq.A00, c5151Mhq.A01, c5151Mhq.A02, list3, c5151Mhq.A06, c5151Mhq.A07, c5151Mhq.A05, c5151Mhq.A04)));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r43 instanceof NGb) {
                    z9 = ((NGb) r43).$t == 10;
                }
                if (z9) {
                    nGb4 = (NGb) r43;
                    int i8 = nGb4.A01;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        nGb4.A01 = i8 - Integer.MIN_VALUE;
                    } else {
                        nGb4 = new NGb(this, r43, 10);
                    }
                } else {
                    nGb4 = new NGb(this, r43, 10);
                }
                obj3 = nGb4.A05;
                r6 = 1HI.A02;
                int i9 = nGb4.A01;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen = (Sen) this.A00;
                8Jm r2 = (afs) obj;
                if (r2 instanceof 8Jm) {
                    8Jm r3 = r2;
                    if (r3 != null && (r1 = (63B) r3.A00) != null && (nwd = (NWD) r1.Cue()) != null && (interfaceC6877NYuDch = nwd.Dch()) != null) {
                        ImmutableList immutableListDC9 = interfaceC6877NYuDch.DC9();
                        ArrayList arrayListA0z3 = 001.A0z();
                        Iterator it2 = immutableListDC9.iterator();
                        while (it2.hasNext()) {
                            InterfaceC6959Nao interfaceC6959NaoAFw = ((NWC) it2.next()).AFw();
                            NWG nwgClc = interfaceC6959NaoAFw.Clc();
                            if (nwgClc == null || (immutableListBZF = nwgClc.BZF()) == null) {
                                arrayListA0z2 = QJa.A00;
                            } else {
                                arrayListA0z2 = 001.A0z();
                                Iterator it3 = immutableListBZF.iterator();
                                while (it3.hasNext()) {
                                    NWE nweCQD = ((NWF) it3.next()).CQD();
                                    if (nweCQD != null) {
                                        arrayListA0z2.add(AbstractC5342Mmm.A01(nweCQD.AFv()));
                                    }
                                }
                            }
                            EnumC4208MGa enumC4208MGaA00 = EnumC4208MGa.A00(interfaceC6959NaoAFw.getId());
                            String id = interfaceC6959NaoAFw.getId();
                            if (id == null) {
                                id = "";
                            }
                            String name = interfaceC6959NaoAFw.getName();
                            if (name == null) {
                                name = "";
                            }
                            String uri = interfaceC6959NaoAFw.getUri();
                            int iC9i = interfaceC6959NaoAFw.C9i();
                            String strValueOf = String.valueOf(interfaceC6959NaoAFw.C3K());
                            try {
                                mbzValueOf = MBZ.valueOf(Dhg.A0i(strValueOf));
                            } catch (IllegalArgumentException e) {
                                0sS.A0N("ImagineCanvasResponse", e, 0SF.A0b("Invalid layout type: ", strValueOf));
                                mbzValueOf = MBZ.IMAGE_WITH_TEXT;
                            }
                            csz.A0i(mbzValueOf);
                            C4447MPw c4447MPw = new C4447MPw();
                            c4447MPw.A02 = enumC4208MGaA00;
                            c4447MPw.A04 = id;
                            c4447MPw.A06 = name;
                            c4447MPw.A05 = uri;
                            c4447MPw.A00 = iC9i;
                            c4447MPw.A01 = mbzValueOf;
                            c4447MPw.A03 = null;
                            c4447MPw.A07 = arrayListA0z2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z3.add(c4447MPw);
                        }
                        String strCqc = interfaceC6877NYuDch.Cqc();
                        if (!arrayListA0z3.isEmpty()) {
                            N4M n4m = new N4M();
                            n4m.A01 = arrayListA0z3;
                            n4m.A00 = strCqc;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj5 = n4m;
                        }
                    }
                    objA00 = NGb.A00(obj5, nGb4, sen);
                    if (objA00 == r6) {
                        return r6;
                    }
                    return Unit.INSTANCE;
                }
                if (!(r2 instanceof M4F)) {
                    throw 18k.A1A();
                }
                obj5 = N4N.A00;
                objA00 = NGb.A00(obj5, nGb4, sen);
                if (objA00 == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 3:
                if (r43 instanceof NGb) {
                    z8 = ((NGb) r43).$t == 11;
                }
                if (z8) {
                    nGb3 = (NGb) r43;
                    int i10 = nGb3.A01;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        nGb3.A01 = i10 - Integer.MIN_VALUE;
                    } else {
                        nGb3 = new NGb(this, r43, 11);
                    }
                } else {
                    nGb3 = new NGb(this, r43, 11);
                }
                obj3 = nGb3.A05;
                r6 = 1HI.A02;
                int i11 = nGb3.A01;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen2 = (Sen) this.A00;
                afs afsVar = (afs) obj;
                if (afsVar instanceof 8Jm) {
                    InterfaceC6824NWt interfaceC6824NWt = (InterfaceC6824NWt) HqD.A0n(afsVar);
                    ImmutableList immutableListDO4 = null;
                    if (interfaceC6824NWt == null || (interfaceC6823NWsDcx = interfaceC6824NWt.Dcx()) == null || (immutableListDO4 = interfaceC6823NWsDcx.DO3()) == null) {
                        listA08 = QJa.A00;
                        if (immutableListDO4 != null) {
                            it = immutableListDO4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    interfaceC6822NWrALG = ((NZ4) it.next()).ALG();
                                    if (interfaceC6822NWrALG == null && (immutableListDO3 = interfaceC6822NWrALG.DO3()) != null) {
                                        arrayListA03 = 39B.A02(immutableListDO3);
                                        Iterator it4 = immutableListDO3.iterator();
                                        while (it4.hasNext()) {
                                            AbstractC5342Mmm.A0D(arrayListA03, it4);
                                        }
                                    }
                                }
                            }
                        }
                        C4368MMu c4368MMu = new C4368MMu();
                        c4368MMu.A00 = arrayListA03;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        N4K n4k = new N4K();
                        n4k.A01 = listA08;
                        n4k.A00 = c4368MMu;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj4 = n4k;
                    } else {
                        Iterator it5 = immutableListDO4.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                InterfaceC6819NWo interfaceC6819NWoALF = ((NZ4) it5.next()).ALF();
                                if (interfaceC6819NWoALF != null) {
                                    listA08 = AbstractC5342Mmm.A08(interfaceC6819NWoALF);
                                }
                            } else {
                                listA08 = QJa.A00;
                                if (immutableListDO4 != null) {
                                }
                                C4368MMu c4368MMu2 = new C4368MMu();
                                c4368MMu2.A00 = arrayListA03;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                N4K n4k2 = new N4K();
                                n4k2.A01 = listA08;
                                n4k2.A00 = c4368MMu2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                obj4 = n4k2;
                            }
                            it = immutableListDO4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    interfaceC6822NWrALG = ((NZ4) it.next()).ALG();
                                    if (interfaceC6822NWrALG == null) {
                                    }
                                }
                            }
                            C4368MMu c4368MMu3 = new C4368MMu();
                            c4368MMu3.A00 = arrayListA03;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            N4K n4k3 = new N4K();
                            n4k3.A01 = listA08;
                            n4k3.A00 = c4368MMu3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj4 = n4k3;
                        }
                    }
                    arrayListA03 = QJa.A00;
                    C4368MMu c4368MMu4 = new C4368MMu();
                    c4368MMu4.A00 = arrayListA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    N4K n4k4 = new N4K();
                    n4k4.A01 = listA08;
                    n4k4.A00 = c4368MMu4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj4 = n4k4;
                } else {
                    if (!(afsVar instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    obj4 = N4N.A00;
                }
                objA00 = NGb.A00(obj4, nGb3, sen2);
                if (objA00 == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 4:
                NRX nrx = (NRX) obj;
                if (nrx instanceof N4P) {
                    C5330Mma c5330Mma = (C5330Mma) this.A00;
                    C5318MmN c5318MmN = c5330Mma.A02;
                    if (c5318MmN != null) {
                        c5318MmN.A07 = ((N4P) nrx).A00;
                    }
                    Yoq yoq5 = c5330Mma.A0H;
                    do {
                        value11 = yoq5.getValue();
                        c5344Mmo2 = (C5344Mmo) value11;
                        list2 = ((N4P) nrx).A01;
                        str5 = c5344Mmo2.A0E;
                        if (str5 == null) {
                            C4429MPe c4429MPe = (C4429MPe) QJb.A0y(list2);
                            str5 = c4429MPe != null ? c4429MPe.A03 : null;
                        }
                        C4429MPe c4429MPe2 = (C4429MPe) QJb.A0y(list2);
                        if (c4429MPe2 == null || (enumC4208MGa2 = c4429MPe2.A01) == null) {
                            enumC4208MGa2 = c5344Mmo2.A05;
                        }
                    } while (!yoq5.AYl(value11, C5344Mmo.A00(null, null, null, enumC4208MGa2, null, null, c5344Mmo2, null, 0Rv.A0C, null, null, str5, null, null, null, list2, null, null, null, 0, 0, -131521, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else if (nrx instanceof N4R) {
                    Yoq yoq6 = ((C5330Mma) this.A00).A0H;
                    do {
                        value10 = yoq6.getValue();
                    } while (!yoq6.AYl(value10, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value10, null, 0Rv.A01, null, null, null, null, null, null, null, null, null, null, 0, 0, -131073, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else {
                    if (!(nrx instanceof N4Q)) {
                        throw 18k.A1A();
                    }
                    Yoq yoq7 = ((C5330Mma) this.A00).A0H;
                    do {
                        value9 = yoq7.getValue();
                    } while (!yoq7.AYl(value9, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value9, null, 0Rv.A0N, null, null, null, null, null, null, null, null, null, null, 0, 0, -131073, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                }
                return Unit.INSTANCE;
            case 5:
                NRX nrx2 = (NRX) obj;
                if (nrx2 instanceof N4P) {
                    C5330Mma c5330Mma2 = (C5330Mma) this.A00;
                    C5318MmN c5318MmN2 = c5330Mma2.A02;
                    if (c5318MmN2 != null) {
                        c5318MmN2.A07 = ((N4P) nrx2).A00;
                    }
                    Yoq yoq8 = c5330Mma2.A0H;
                    do {
                        value8 = yoq8.getValue();
                        c5344Mmo = (C5344Mmo) value8;
                        list = ((N4P) nrx2).A01;
                        str4 = c5344Mmo.A0E;
                        if (str4 == null) {
                            C4429MPe c4429MPe3 = (C4429MPe) QJb.A0y(list);
                            str4 = c4429MPe3 != null ? c4429MPe3.A03 : null;
                        }
                        C4429MPe c4429MPe4 = (C4429MPe) QJb.A0y(list);
                        if (c4429MPe4 == null || (enumC4208MGa = c4429MPe4.A01) == null) {
                            enumC4208MGa = c5344Mmo.A05;
                        }
                    } while (!yoq8.AYl(value8, C5344Mmo.A00(null, null, null, enumC4208MGa, null, null, c5344Mmo, null, 0Rv.A0C, null, null, str4, null, null, null, list, null, null, null, 0, 0, -131521, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                }
                return Unit.INSTANCE;
            case 6:
                Fv3.A1Y(this.A00, obj);
                return Unit.INSTANCE;
            case 7:
                MC5 mc5 = (MC5) obj;
                C5318MmN c5318MmN3 = ((C1743LCt) this.A00).A04;
                if (c5318MmN3 != null) {
                    c5318MmN3.A05 = mc5.ordinal() == 4 ? "wardrobe" : null;
                }
                return Unit.INSTANCE;
            case 8:
                C5129MhT c5129MhT = (C5129MhT) obj;
                Yoq yoq9 = ((C1743LCt) this.A00).A0L;
                do {
                    value7 = yoq9.getValue();
                } while (!yoq9.AYl(value7, C5344Mmo.A00(null, null, c5129MhT.A00, null, null, null, (C5344Mmo) value7, null, null, null, null, null, null, null, null, null, c5129MhT.A01, null, null, 0, 0, -5242881, 3, false, false, false, false, false, false, false, false, c5129MhT.A03, false, false, c5129MhT.A02)));
                return Unit.INSTANCE;
            case 9:
                C5108Mh8 c5108Mh8 = (C5108Mh8) obj;
                C3969M6n c3969M6n = (C3969M6n) this.A00;
                if (c5108Mh8 != null && (view3 = ((Fragment) c3969M6n).mView) != null && (context = view3.getContext()) != null) {
                    String strA11 = c5108Mh8.A00;
                    if (strA11 == null) {
                        strA11 = AbstractC1601L6u.A11(context);
                    }
                    Function0 function0 = c5108Mh8.A01;
                    String string5 = context.getString(2132029389);
                    if (function0 == null) {
                        string5 = null;
                    }
                    C3969M6n.A04(c3969M6n, new NND(strA11, string5, 9, function0));
                }
                return Unit.INSTANCE;
            case 10:
                if (r43 instanceof NGb) {
                    z7 = ((NGb) r43).$t == 21;
                }
                if (z7) {
                    nGb2 = (NGb) r43;
                    int i12 = nGb2.A01;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        nGb2.A01 = i12 - Integer.MIN_VALUE;
                    } else {
                        nGb2 = new NGb(this, r43, 21);
                    }
                } else {
                    nGb2 = new NGb(this, r43, 21);
                }
                obj3 = nGb2.A05;
                r6 = 1HI.A02;
                int i13 = nGb2.A01;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen3 = (Sen) this.A00;
                afs afsVar2 = (afs) obj;
                if (!(afsVar2 instanceof M4F)) {
                    if (!(afsVar2 instanceof 8Jm)) {
                        throw 18k.A1A();
                    }
                    NXA nxa = (NXA) HqD.A0n(afsVar2);
                    if (nxa == null || (nx9DSD = nxa.DSD()) == null || (imagineVideoGenerationA00 = AbstractC5191Mib.A00(nx9DSD.AG1(), null, null)) == null) {
                        string4 = "Unable to fetch video generation";
                    } else {
                        n4x = new N4X(imagineVideoGenerationA00);
                    }
                    objA00 = NGb.A00(n4x, nGb2, sen3);
                    if (objA00 == r6) {
                        return r6;
                    }
                    return Unit.INSTANCE;
                }
                Object obj6 = ((M4F) afsVar2).A00;
                0sS.A0K("ImagineVideoRepository", "Failed to fetch video generation", new Object[]{obj6});
                string4 = obj6.toString();
                n4x = new N4W(string4);
                objA00 = NGb.A00(n4x, nGb2, sen3);
                if (objA00 == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 11:
                C5339Mmj c5339Mmj = (C5339Mmj) obj;
                M8K m8k = (M8K) this.A00;
                Yoq yoq10 = (Yoq) m8k.A05.getValue();
                do {
                    value6 = yoq10.getValue();
                    c5341Mml = (C5341Mml) value6;
                    if (c5339Mmj.A0h) {
                        resourcesA0A = 7Bs.A0A(m8k);
                        i6 = 2132029516;
                    } else {
                        boolean z10 = AbstractC1602L6v.A0v(m8k).A03 instanceof ImagineVideoParams.StartingAsset.UserImage;
                        resourcesA0A = 7Bs.A0A(m8k);
                        i6 = 2132029483;
                        if (z10) {
                            i6 = 2132029469;
                        }
                    }
                    string2 = resourcesA0A.getString(i6);
                    csz.A0p(string2);
                    if (c5339Mmj.A0h) {
                        num2 = 0Rv.A01;
                        strA0i = 18l.A0i(7Bs.A0A(m8k), 2132029500);
                        string3 = 7Bs.A0A(m8k).getString(2132029500);
                        z6 = !c5339Mmj.A0Q;
                        i7 = 114;
                    } else if (c5339Mmj.A0X) {
                        num2 = 0Rv.A01;
                        strA0i = 18l.A0i(7Bs.A0A(m8k), 2132029480);
                        string3 = 7Bs.A0A(m8k).getString(2132029480);
                        z6 = c5339Mmj.A0P;
                        i7 = 115;
                    } else {
                        listSingletonList = QJa.A00;
                    }
                    listSingletonList = Collections.singletonList(new C4838McU(null, z6 ? MGY.A2b : MGY.A1M, z6 ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string3, num2, strA0i, L7H.A02(m8k, i7), z6));
                } while (!yoq10.AYl(value6, C5341Mml.A00(null, null, null, null, c5341Mml, null, null, null, string2, null, listSingletonList, null, 1073217406, 0L, false, false, false, false, false, false, false)));
                return Unit.INSTANCE;
            case 12:
                if (obj instanceof C5103Mh3) {
                    M8K m8k2 = (M8K) this.A00;
                    ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) m8k2.A06.getValue();
                    Context context2 = m8k2.getContext();
                    if (context2 != null) {
                        NIU niuA14 = AbstractC1600L6t.A14(m8k2, 121);
                        N05 n05 = InterfaceC6746NTp.A00;
                        Application application = imagineVideoViewModel.A0B;
                        n05.A00(context2, new C4746May(new DialogInterfaceOnClickListenerC5390Mna(imagineVideoViewModel, 22), application.getString(2132029494)), new C4746May(new DialogInterfaceOnClickListenerC5366MnC(imagineVideoViewModel, niuA14, 4), application.getString(2132029492)), application.getString(2132029495), application.getString(imagineVideoViewModel.A0S ? 2132029493 : 2132029491)).show();
                    }
                }
                return Unit.INSTANCE;
            case 13:
                C5314MmH c5314MmH = ((C4369MMv) obj).A00;
                MZE mze = new MZE();
                C5110MhA c5110MhA = (C5110MhA) this.A00;
                4zL r4 = c5110MhA.A00.A00;
                if (r4 != null && (viewCJm = r4.CJm()) != null) {
                    mze.A00(viewCJm.findViewWithTag(c5110MhA.A01), viewCJm, C6612NOj.A03(c5314MmH, 14));
                }
                return Unit.INSTANCE;
            case 14:
                1xS r5 = (1xS) obj;
                int i14 = r5.A00;
                InterfaceC6681NRb interfaceC6681NRb = (InterfaceC6681NRb) r5.A01;
                if (interfaceC6681NRb instanceof C6152N4f) {
                    Yoq yoq11 = ((LDL) this.A00).A06;
                    do {
                        value5 = yoq11.getValue();
                        c5141Mhg2 = (C5141Mhg) yoq11.getValue();
                        String str6 = ((C6152N4f) interfaceC6681NRb).A00;
                        if (str6 == null) {
                            str6 = "";
                        }
                        QJa qJa = QJa.A00;
                        C4855Mcm c4855Mcm = new C4855Mcm(null, "", null, Collections.singletonList(C5307Mm5.A02(new N6B(new C4853Mck(str6, qJa), null, null, null, null, null, null, false))), qJa, qJa, null);
                        c6155N4i = new C6155N4i();
                        c6155N4i.A03 = c4855Mcm;
                        c6155N4i.A00 = i14 + 1;
                        c6155N4i.A01 = "";
                        c6155N4i.A02 = "";
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq11.AYl(value5, new C5141Mhg(c5141Mhg2.A01, c6155N4i, c5141Mhg2.A03, c5141Mhg2.A05, c5141Mhg2.A04, c5141Mhg2.A00)));
                } else if (!(interfaceC6681NRb instanceof C6154N4h)) {
                    if (!(interfaceC6681NRb instanceof C6153N4g)) {
                        throw 18k.A1A();
                    }
                    Yoq yoq12 = ((LDL) this.A00).A06;
                    do {
                        value4 = yoq12.getValue();
                        c5141Mhg = (C5141Mhg) yoq12.getValue();
                        C4780MbX c4780MbX = new C4780MbX();
                        c4780MbX.A01 = "";
                        c4780MbX.A02 = true;
                        c4780MbX.A00 = "";
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c6156N4j = new C6156N4j();
                        c6156N4j.A00 = c4780MbX;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq12.AYl(value4, new C5141Mhg(c5141Mhg.A01, c6156N4j, c5141Mhg.A03, c5141Mhg.A05, c5141Mhg.A04, c5141Mhg.A00)));
                }
                return Unit.INSTANCE;
            case 15:
                ((Fragment) this.A00).requireContext();
                return Unit.INSTANCE;
            case 16:
                if (r43 instanceof NGb) {
                    z5 = ((NGb) r43).$t == 22;
                }
                if (z5) {
                    nGb = (NGb) r43;
                    int i15 = nGb.A01;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i15 - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r43, 22);
                    }
                } else {
                    nGb = new NGb(this, r43, 22);
                }
                obj3 = nGb.A05;
                r6 = 1HI.A02;
                int i16 = nGb.A01;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen4 = (Sen) this.A00;
                C5141Mhg c5141Mhg3 = (C5141Mhg) obj;
                C4991Mf0 c4991Mf0 = c5141Mhg3.A01;
                InterfaceC6682NRc interfaceC6682NRc = c5141Mhg3.A02;
                if (!(interfaceC6682NRc instanceof C6155N4i)) {
                    interfaceC6682NRc = null;
                }
                objA00 = NGb.A00(02y.A00(c4991Mf0, interfaceC6682NRc), nGb, sen4);
                if (objA00 == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 17:
                InterfaceC6689NRj interfaceC6689NRj2 = (InterfaceC6689NRj) obj;
                C4013M8k c4013M8k = (C4013M8k) this.A00;
                C5088Mgn c5088Mgn2 = (C5088Mgn) c4013M8k.A03.getValue();
                C6024MzY c6024MzYA0J3 = c4013M8k.A0J();
                C5088Mgn.A00(c6024MzYA0J3 != null ? c6024MzYA0J3.getView() : null, c5088Mgn2, interfaceC6689NRj2, C6563NMl.A03(c4013M8k, 34), C6563NMl.A03(c4013M8k, 35), C6563NMl.A03(c4013M8k, 36), C6564NMm.A05(84));
                yoq = c4013M8k.A0Q().A06;
                obj2 = C6197N6b.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 18:
                Fuj fuj = (Fuj) this.A00;
                M71 m71 = new M71();
                m71.A00 = obj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objEmit = fuj.emit(m71, r43);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case 19:
                interfaceC6689NRj = (InterfaceC6689NRj) obj;
                C4015M8m c4015M8m = (C4015M8m) this.A00;
                c5088Mgn = (C5088Mgn) c4015M8m.A04.getValue();
                C6024MzY c6024MzYA0J4 = c4015M8m.A0J();
                view2 = c6024MzYA0J4 != null ? c6024MzYA0J4.getView() : null;
                function0A03 = C6563NMl.A03(c4015M8m, 51);
                function0A04 = C6563NMl.A03(c4015M8m, 52);
                function0A05 = C6563NMl.A03(c4015M8m, 53);
                function0A06 = C6564NMm.A05(100);
                C5088Mgn.A00(view2, c5088Mgn, interfaceC6689NRj, function0A03, function0A04, function0A05, function0A06);
                return Unit.INSTANCE;
            case 20:
                C4015M8m.A06((C4015M8m) this.A00, 001.A1V(obj));
                return Unit.INSTANCE;
            case 21:
                boolean zA1V = 001.A1V(obj);
                C4015M8m c4015M8m2 = (C4015M8m) this.A00;
                AlertDialog alertDialog = c4015M8m2.A00;
                if (zA1V) {
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                    Context context3 = c4015M8m2.getContext();
                    if (context3 != null) {
                        alertDialogA01 = AbstractC4545MTw.A00(context3, 2132029224, false);
                        alertDialogA01.show();
                    }
                    return Unit.INSTANCE;
                }
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                alertDialogA01 = null;
                c4015M8m2.A00 = alertDialogA01;
                return Unit.INSTANCE;
            case 22:
                MJ5 mj5 = (MJ5) obj;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) this.A00;
                C4376MNd c4376MNd = null;
                if (mj5 instanceof M7H) {
                    C5328MmY c5328MmY = deterministicThreadAIViewModel.A03;
                    C5328MmY.A05(c5328MmY, C5328MmY.A01(c5328MmY), "error_state");
                    C5279Ml6 c5279Ml6 = deterministicThreadAIViewModel.A04;
                    Throwable th = ((M7H) mj5).A00;
                    if (th instanceof CancellationException) {
                        s = 4;
                    } else {
                        if (th == null || (message = th.getMessage()) == null) {
                            message = "Missing error message";
                        }
                        C5279Ml6.A01(c5279Ml6, "query_failure_reason", message);
                        s = 3;
                    }
                    C5279Ml6.A02(c5279Ml6, s);
                    Yoq yoq13 = deterministicThreadAIViewModel.A09;
                    if (((C5142Mhh) yoq13.getValue()).A00 instanceof M79) {
                        MJ3 mj3 = ((C5142Mhh) yoq13.getValue()).A00;
                        csz.A0t(mj3, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.ThreadTaskPromptUIState.Data");
                        C5143Mhi c5143Mhi2 = ((M79) mj3).A00;
                        if (c5143Mhi2.A03 == null && c5143Mhi2.A04 == null && c5143Mhi2.A05 == null && c5143Mhi2.A00 == null) {
                            do {
                                value3 = yoq13.getValue();
                                c5142Mhh2 = (C5142Mhh) value3;
                                IllegalStateException illegalStateExceptionA0Q = 001.A0Q("There is no prompts");
                                m7a = new M7A();
                                m7a.A00 = illegalStateExceptionA0Q;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq13.AYl(value3, C5142Mhh.A00(m7a, c5142Mhh2.A01, c5142Mhh2.A02, c5142Mhh2.A05, c5142Mhh2.A03, c5142Mhh2.A04)));
                        }
                    }
                } else {
                    if (!(mj5 instanceof M7I)) {
                        throw 18k.A1A();
                    }
                    C5143Mhi c5143Mhi3 = ((M7I) mj5).A00;
                    deterministicThreadAIViewModel.A00++;
                    Yoq yoq14 = deterministicThreadAIViewModel.A09;
                    MJ3 mj4 = ((C5142Mhh) yoq14.getValue()).A00;
                    if ((mj4 instanceof M79) && (m710 = (M79) mj4) != null && (c5143Mhi = m710.A00) != null) {
                        C4376MNd c4376MNd2 = c5143Mhi3.A00;
                        int length3 = -1;
                        int length4 = (c4376MNd2 == null || (str3 = c4376MNd2.A00) == null) ? -1 : str3.length();
                        C4376MNd c4376MNd3 = c5143Mhi.A00;
                        if (c4376MNd3 != null && (str2 = c4376MNd3.A00) != null) {
                            length3 = str2.length();
                        }
                        if (length4 < length3) {
                            c4376MNd = c4376MNd3;
                        } else if (c4376MNd2 != null) {
                            String str7 = c4376MNd2.A00;
                            csz.A0n(str7);
                            c4376MNd = new C4376MNd();
                            c4376MNd.A00 = str7;
                            c4376MNd.A01 = true;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        List list4 = c5143Mhi3.A04;
                        if (list4 == null || list4.isEmpty()) {
                            list4 = c5143Mhi.A04;
                        }
                        List list5 = c5143Mhi3.A03;
                        if (list5 == null || list5.isEmpty()) {
                            list5 = c5143Mhi.A03;
                        }
                        List list6 = c5143Mhi3.A05;
                        if (list6 == null || list6.isEmpty()) {
                            list6 = c5143Mhi.A05;
                        }
                        String str8 = c5143Mhi3.A01;
                        if (str8 == null) {
                            str8 = c5143Mhi.A01;
                        }
                        String str9 = c5143Mhi3.A02;
                        if (str9 == null) {
                            str9 = c5143Mhi.A02;
                        }
                        c5143Mhi3 = new C5143Mhi(c4376MNd, str8, str9, list4, list5, list6);
                    }
                    C5279Ml6.A00(deterministicThreadAIViewModel.A04, String.format("chunk_%d_received", Dhh.A1b(Integer.valueOf(deterministicThreadAIViewModel.A00), 1)));
                    do {
                        value2 = yoq14.getValue();
                        c5142Mhh = (C5142Mhh) value2;
                        csz.A0q(c5143Mhi3, 0);
                        m79 = new M79();
                        m79.A00 = c5143Mhi3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq14.AYl(value2, C5142Mhh.A00(m79, c5143Mhi3.A01, c5143Mhi3.A02, c5142Mhh.A05, c5142Mhh.A03, c5142Mhh.A04)));
                }
                return Unit.INSTANCE;
            case 23:
                MJ6 mj6 = (MJ6) obj;
                if (mj6 instanceof M7J) {
                    AbstractC3907M3x abstractC3907M3x = (AbstractC3907M3x) this.A00;
                    M7J m7j = (M7J) mj6;
                    String str10 = m7j.A01;
                    MetaAIPsiConversationModel metaAIPsiConversationModel = m7j.A00;
                    boolean zA1Q = 18m.A1Q(str10, metaAIPsiConversationModel);
                    Bundle bundle = new Bundle(0);
                    bundle.putString("USER_PROMPT_KEY", str10);
                    0Da.A02(bundle, metaAIPsiConversationModel, "CONVERSATION_MODEL_KEY");
                    bundle.putBoolean("IS_SINGLE_FRAGMENT", false);
                    AbstractC5296Mlq.A02(bundle, abstractC3907M3x, M8F.class, zA1Q);
                } else if (mj6 instanceof M7L) {
                    AbstractC3907M3x abstractC3907M3x2 = (AbstractC3907M3x) this.A00;
                    abstractC3907M3x2.A0O(new C6516NKq(abstractC3907M3x2.requireContext().getString(2132035655), abstractC3907M3x2, 19));
                } else if (!(mj6 instanceof M7K)) {
                    throw 18k.A1A();
                }
                LDH.A00(M7K.A00, (LDH) ((M8Z) this.A00).A00.getValue());
                return Unit.INSTANCE;
            case 24:
                InterfaceC6684NRe interfaceC6684NRe = (InterfaceC6684NRe) obj;
                if (!(interfaceC6684NRe instanceof N4y)) {
                    if (interfaceC6684NRe instanceof C6163N4r) {
                        m40 = (M40) this.A00;
                        AlertDialog alertDialog2 = m40.A00;
                        if (alertDialog2 != null) {
                            alertDialog2.dismiss();
                        }
                        m40.A00 = null;
                        C5305Mm2 c5305Mm2 = ((N0Q) m40.A0D()).A02;
                        if (c5305Mm2 != null) {
                            c5305Mm2.A03("compose_schedule_button", 4NS.A0N());
                        }
                        fumVar = ((N0Q) m40.A0D()).A06;
                        boolA0M = 001.A0M();
                        i5 = 80;
                    } else {
                        if (interfaceC6684NRe instanceof C6167N4v) {
                            m40 = (M40) this.A00;
                            int i17 = ((C6167N4v) interfaceC6684NRe).A00;
                            AlertDialog alertDialog3 = m40.A00;
                            if (alertDialog3 != null) {
                                alertDialog3.dismiss();
                            }
                            Context context4 = m40.getContext();
                            if (context4 != null) {
                                alertDialogA00 = AbstractC4545MTw.A00(context4, i17, false);
                                alertDialogA00.show();
                            }
                            r0 = m40.A01;
                            yoq = AbstractC1600L6t.A0o(r0).A07;
                            obj2 = N4z.A00;
                            yoq.Fpa(obj2);
                        } else if (interfaceC6684NRe instanceof C6169N4x) {
                            m40 = (M40) this.A00;
                            AlertDialog alertDialog4 = m40.A00;
                            if (alertDialog4 != null) {
                                alertDialog4.dismiss();
                            }
                            alertDialogA00 = null;
                        }
                        m40.A00 = alertDialogA00;
                        r0 = m40.A01;
                        yoq = AbstractC1600L6t.A0o(r0).A07;
                        obj2 = N4z.A00;
                        yoq.Fpa(obj2);
                    }
                    return Unit.INSTANCE;
                }
                m40 = (M40) this.A00;
                AlertDialog alertDialog5 = m40.A00;
                if (alertDialog5 != null) {
                    alertDialog5.dismiss();
                }
                m40.A00 = null;
                C5305Mm2 c5305Mm3 = ((N0Q) m40.A0D()).A02;
                if (c5305Mm3 != null) {
                    c5305Mm3.A03("save_button", 4NS.A0N());
                }
                fumVar = ((N0Q) m40.A0D()).A06;
                boolA0M = 001.A0M();
                i5 = 79;
                fumVar.invoke(boolA0M, C6563NMl.A03(m40, i5));
                r0 = m40.A01;
                yoq = AbstractC1600L6t.A0o(r0).A07;
                obj2 = N4z.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 25:
                InterfaceC6684NRe interfaceC6684NRe2 = (InterfaceC6684NRe) obj;
                if (!(interfaceC6684NRe2 instanceof C6166N4u)) {
                    if (interfaceC6684NRe2 instanceof C6163N4r) {
                        m45 = (M45) this.A00;
                        AlertDialog alertDialog6 = m45.A00;
                        if (alertDialog6 != null) {
                            alertDialog6.dismiss();
                        }
                        m45.A00 = null;
                        c6160N4o = new C6160N4o();
                    } else {
                        if (interfaceC6684NRe2 instanceof C6167N4v) {
                            m45 = (M45) this.A00;
                            int i18 = ((C6167N4v) interfaceC6684NRe2).A00;
                            AlertDialog alertDialog7 = m45.A00;
                            if (alertDialog7 != null) {
                                alertDialog7.dismiss();
                            }
                            Context context5 = m45.getContext();
                            if (context5 != null) {
                                AlertDialog alertDialogA02 = AbstractC4545MTw.A00(context5, i18, false);
                                alertDialogA02.show();
                                m45.A00 = alertDialogA02;
                            }
                        } else if (interfaceC6684NRe2 instanceof C6169N4x) {
                            m45 = (M45) this.A00;
                            AlertDialog alertDialog8 = m45.A00;
                            if (alertDialog8 != null) {
                                alertDialog8.dismiss();
                            }
                            m45.A00 = null;
                            Dialog dialog = m45.A01;
                            if (dialog != null) {
                                dialog.dismiss();
                            }
                            Context context6 = m45.getContext();
                            if (context6 != null) {
                                C6563NMl c6563NMlA03 = C6563NMl.A03(m45, 86);
                                Dialog dialogA00 = InterfaceC6746NTp.A00.A00(context6, new C4746May(DialogInterfaceOnClickListenerC5387MnX.A00, context6.getString(R.string.ok)), null, context6.getString(2132024083), context6.getString(2132029748));
                                dialogA00.setOnDismissListener(new DialogInterfaceOnDismissListenerC5391Mnb(c6563NMlA03, 6));
                                dialogA00.show();
                                m45.A01 = dialogA00;
                            }
                        } else if (interfaceC6684NRe2 instanceof C6164N4s) {
                            m45 = (M45) this.A00;
                            Dhh.A0V().A0A(m45.requireContext(), 4HW.A0F(09E.A04(0SF.A0b("https://www.facebook.com/profile.php?id=", ((C6164N4s) interfaceC6684NRe2).A00))));
                        } else if (interfaceC6684NRe2 instanceof C6165N4t) {
                            m45 = (M45) this.A00;
                            Function1 function1 = ((N0W) m45.A0D()).A04;
                            if (function1 != null) {
                                function1.invoke(((C6165N4t) interfaceC6684NRe2).A00);
                            }
                        }
                        r0 = m45.A03;
                        yoq = AbstractC1600L6t.A0o(r0).A07;
                        obj2 = N4z.A00;
                        yoq.Fpa(obj2);
                    }
                    return Unit.INSTANCE;
                }
                m45 = (M45) this.A00;
                String str11 = ((C6166N4u) interfaceC6684NRe2).A00;
                csz.A0n(str11);
                C6161N4p c6161N4p = new C6161N4p();
                c6161N4p.A00 = str11;
                c6160N4o = c6161N4p;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                M45.A01(m45, c6160N4o);
                r0 = m45.A03;
                yoq = AbstractC1600L6t.A0o(r0).A07;
                obj2 = N4z.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 26:
                List list7 = (List) obj;
                if (!list7.isEmpty() && (c4358MMi = ((ScheduleMessageViewModel) this.A00).A06) != null && c4358MMi.A07 && !c4358MMi.A06) {
                    c4358MMi.A00++;
                    if (!c4358MMi.A05) {
                        c4358MMi.A05 = true;
                        c4358MMi.A01.markerPoint(814298918, "first_suggestion_received");
                    }
                    c4358MMi.A01.markerPoint(814298918, 0SF.A0j("chunk_", "_received", c4358MMi.A00));
                }
                Yoq yoq15 = ((ScheduleMessageViewModel) this.A00).A08;
                do {
                    value = yoq15.getValue();
                    c5331Mmb = (C5331Mmb) value;
                    c5130MhU = c5331Mmb.A04;
                    List list8 = c5130MhU.A01;
                    ArrayList<C5165Mi4> arrayListA0z4 = 001.A0z();
                    for (Object obj7 : list8) {
                        Integer num3 = ((C5165Mi4) obj7).A01;
                        if (num3 != 0Rv.A0C && num3 != 0Rv.A0N) {
                            arrayListA0z4.add(obj7);
                        }
                    }
                    ArrayList arrayListA0z5 = 001.A0z();
                    for (Object obj8 : list7) {
                        if (((C5165Mi4) obj8).A01 == 0Rv.A00) {
                            arrayListA0z5.add(obj8);
                        }
                    }
                    LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA0z5));
                    for (Object obj9 : arrayListA0z5) {
                        linkedHashMapA0m.put(((C5165Mi4) obj9).A03, obj9);
                    }
                    arrayListA02 = 39B.A02(arrayListA0z4);
                    for (C5165Mi4 c5165Mi4 : arrayListA0z4) {
                        Integer num4 = c5165Mi4.A01;
                        if (num4 == 0Rv.A00) {
                            String str12 = c5165Mi4.A03;
                            C5165Mi4 c5165Mi5 = (C5165Mi4) linkedHashMapA0m.get(str12);
                            if (c5165Mi5 != null) {
                                c5165Mi4 = new C5165Mi4(num4, str12, c5165Mi4.A05, c5165Mi4.A02, c5165Mi4.A09, c5165Mi4.A08, c5165Mi4.A04, c5165Mi4.A06, c5165Mi4.A0A, c5165Mi4.A07, c5165Mi5.A0C, c5165Mi4.A0B, c5165Mi4.A00);
                            }
                        }
                        arrayListA02.add(c5165Mi4);
                    }
                    arrayListA0z = 001.A0z();
                    for (Object obj10 : list7) {
                        if (((C5165Mi4) obj10).A01 != 0Rv.A00) {
                            arrayListA0z.add(obj10);
                        }
                    }
                } while (!yoq15.AYl(value, C5331Mmb.A00(null, C5130MhU.A00(c5130MhU.A00, NCK.A00(QJb.A1D(arrayListA0z, arrayListA02), 22), c5130MhU.A03, c5130MhU.A02), c5331Mmb, null, null, null, null, null, 0, 0, 0, 524223, false, false, false, false, false, false, false)));
                return Unit.INSTANCE;
            case 27:
                C4757Mb9 c4757Mb9 = (C4757Mb9) obj;
                M8I m8i = (M8I) this.A00;
                MJ8 mj8 = c4757Mb9.A00;
                if (!(mj8 instanceof M7N)) {
                    if (mj8 instanceof M7P) {
                        z3 = false;
                    } else {
                        M8P m8pA02 = M8I.A02(m8i);
                        z4 = c4757Mb9.A01;
                        c6024MzYA0J = m8pA02.A0J();
                        if (c6024MzYA0J != null) {
                            if (z4) {
                                u9o = U9o.A05;
                            } else {
                                u9o = U9o.A04;
                            }
                            C4723Mab c4723Mab = new C4723Mab();
                            c4723Mab.A00 = u9o;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c6024MzYA0J.A02.G2q(new SyG((T0H) null, c4723Mab, (Urq) null, (L9X) null, (C4724Mac) null, (C4725Mad) null, (UlC) null, (Sym) null));
                        }
                        c6024MzYA0J2 = M8I.A02(m8i).A0J();
                        if (c6024MzYA0J2 != null) {
                            if (z4) {
                                t1n = T1n.A05;
                            } else {
                                t1n = T1n.A04;
                            }
                            c6024MzYA0J2.A02.G2q(new SyG((T0H) null, (C4723Mab) null, (Urq) null, new L9X(t1n), (C4724Mac) null, (C4725Mad) null, (UlC) null, (Sym) null));
                        }
                    }
                    return Unit.INSTANCE;
                }
                z3 = true;
                if (!m8i.A00) {
                    m8i.A00 = true;
                    Function1 function2 = ((N0K) M8I.A02(m8i).A00.getValue()).A01;
                    C4371MMx c4371MMx = new C4371MMx();
                    c4371MMx.A00 = z3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC1601L6u.A1X(function2, c4371MMx);
                }
                M8I.A02(m8i).A0O(null);
                M8P m8pA03 = M8I.A02(m8i);
                z4 = c4757Mb9.A01;
                c6024MzYA0J = m8pA03.A0J();
                if (c6024MzYA0J != null) {
                    if (z4) {
                        u9o = U9o.A05;
                    } else {
                        u9o = U9o.A04;
                    }
                    C4723Mab c4723Mab2 = new C4723Mab();
                    c4723Mab2.A00 = u9o;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6024MzYA0J.A02.G2q(new SyG((T0H) null, c4723Mab2, (Urq) null, (L9X) null, (C4724Mac) null, (C4725Mad) null, (UlC) null, (Sym) null));
                }
                c6024MzYA0J2 = M8I.A02(m8i).A0J();
                if (c6024MzYA0J2 != null) {
                    if (z4) {
                        t1n = T1n.A05;
                    } else {
                        t1n = T1n.A04;
                    }
                    c6024MzYA0J2.A02.G2q(new SyG((T0H) null, (C4723Mab) null, (Urq) null, new L9X(t1n), (C4724Mac) null, (C4725Mad) null, (UlC) null, (Sym) null));
                }
                return Unit.INSTANCE;
            case 28:
                C4024M8v c4024M8v = (C4024M8v) this.A00;
                C5088Mgn c5088Mgn3 = c4024M8v.A00;
                c4024M8v.A0I();
                C5088Mgn.A00(null, c5088Mgn3, (InterfaceC6689NRj) obj, C6563NMl.A03(c4024M8v, 120), C6563NMl.A03(c4024M8v, 121), C6563NMl.A03(c4024M8v, 122), C6564NMm.A05(100));
                return Unit.INSTANCE;
            case 29:
                Fragment fragment = (Fragment) this.A00;
                MJE mje = ((C5111MhB) obj).A00;
                if ((mje instanceof M9K) || (mje instanceof M9N)) {
                    abstractC3907M3xA01 = C4003M8a.A01(fragment);
                    abstractC3907M3xA01.A0O(null);
                }
                return Unit.INSTANCE;
            case 30:
                C4020M8r c4020M8r = (C4020M8r) this.A00;
                MJE mje2 = ((C5111MhB) obj).A00;
                if (mje2 instanceof M9K) {
                    c4020M8r.A0L();
                } else if (mje2 instanceof M9N) {
                    c4020M8r.A05.invoke(EnumC4086MBg.BACK);
                    c4020M8r.A0L();
                }
                return Unit.INSTANCE;
            case 31:
                interfaceC6695NRp = (InterfaceC6695NRp) obj;
                M42 m42 = (M42) this.A00;
                contextRequireContext = m42.requireContext();
                taskViewModelA0w = AbstractC1601L6u.A0w(m42);
                viewRequireView = m42.requireView();
                c6562NMkA04 = C6562NMk.A04(m42, 105);
                i4 = 64;
                c6609NOgA01 = null;
                str = "TaskLauncher";
                AbstractC4600MVz.A00(contextRequireContext, viewRequireView, taskViewModelA0w, interfaceC6695NRp, str, c6562NMkA04, c6609NOgA01, i4);
                return Unit.INSTANCE;
            case 32:
                interfaceC6695NRp = (InterfaceC6695NRp) obj;
                M43 m43 = (M43) this.A00;
                contextRequireContext = m43.requireContext();
                taskViewModelA0w = (TaskViewModel) m43.A01.getValue();
                viewRequireView = m43.requireView();
                c6609NOgA01 = C6609NOg.A01(m43, 25);
                i4 = 32;
                c6562NMkA04 = null;
                str = "TaskManagementLauncher";
                AbstractC4600MVz.A00(contextRequireContext, viewRequireView, taskViewModelA0w, interfaceC6695NRp, str, c6562NMkA04, c6609NOgA01, i4);
                return Unit.INSTANCE;
            case 33:
                C5290Mle c5290Mle = (C5290Mle) obj;
                boolean z11 = c5290Mle.A06;
                M46 m46 = (M46) this.A00;
                if (z11) {
                    int i19 = c5290Mle.A00;
                    Context contextRequireContext2 = m46.requireContext();
                    AlertDialog alertDialog9 = m46.A01;
                    if (alertDialog9 != null) {
                        alertDialog9.dismiss();
                    }
                    Number numberA10 = AbstractC1602L6v.A10(AbstractC1600L6t.A0r());
                    ProgressBar progressBar = new ProgressBar(contextRequireContext2);
                    progressBar.setIndeterminate(true);
                    progressBar.setPadding(M46.A01(m46, 16), M46.A01(m46, 16), M46.A01(m46, 16), M46.A01(m46, 16));
                    TextView textView = new TextView(contextRequireContext2);
                    textView.setText(contextRequireContext2.getString(i19));
                    textView.setPadding(M46.A01(m46, 16), M46.A01(m46, 16), M46.A01(m46, 16), M46.A01(m46, 16));
                    LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(contextRequireContext2, 0);
                    linearLayoutA0G.setGravity(16);
                    int iA01 = M46.A01(m46, 24);
                    linearLayoutA0G.setPadding(iA01, iA01, iA01, iA01);
                    linearLayoutA0G.addView(progressBar);
                    linearLayoutA0G.addView(textView);
                    alertDialogCreate2 = AbstractC1603L6w.A09(contextRequireContext2, numberA10).setView(linearLayoutA0G).setCancelable(false).create();
                    alertDialogCreate2.setCanceledOnTouchOutside(false);
                    alertDialogCreate2.show();
                } else {
                    AlertDialog alertDialog10 = m46.A01;
                    if (alertDialog10 != null) {
                        alertDialog10.dismiss();
                    }
                    alertDialogCreate2 = null;
                }
                m46.A01 = alertDialogCreate2;
                return Unit.INSTANCE;
            case 34:
                InterfaceC6696NRq interfaceC6696NRq = (InterfaceC6696NRq) obj;
                if (interfaceC6696NRq instanceof N7M) {
                    M46 m47 = (M46) this.A00;
                    View view4 = ((Fragment) m47).mView;
                    if (view4 != null) {
                        new MZE().A00(null, view4, C6615NOm.A04(interfaceC6696NRq, m47, 155));
                    }
                    ldc = m47.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else if (interfaceC6696NRq instanceof N7O) {
                    M46 m48 = (M46) this.A00;
                    0YG r7 = 18k.A0N(m48.requireActivity());
                    r7.A1T("subscriptions_created", new Bundle(0));
                    r7.A1T("subscriptions_list_refresh", new Bundle(0));
                    M46.A02(m48).A00(null);
                    ldc = m48.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else if (interfaceC6696NRq instanceof N7Q) {
                    M46 m49 = (M46) this.A00;
                    AbstractC1601L6u.A0H(m49).A1T("subscription_edited", new Bundle(0));
                    M46.A02(m49).A00(null);
                    ldc = m49.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else if (interfaceC6696NRq instanceof N7S) {
                    M46 m410 = (M46) this.A00;
                    AlertDialog.Builder builderA09 = AbstractC1603L6w.A09(m410.requireContext(), AbstractC1602L6v.A10(AbstractC1600L6t.A0r()));
                    AlertDialog alertDialog11 = m410.A00;
                    if (alertDialog11 != null) {
                        alertDialog11.dismiss();
                    }
                    AlertDialog alertDialogCreate3 = builderA09.setTitle(2132039780).setMessage(2132039779).setNegativeButton(2132039761, DialogInterfaceOnClickListenerC5389MnZ.A00).setPositiveButton(2132039778, new DialogInterfaceOnClickListenerC5390Mna(m410, 23)).create();
                    alertDialogCreate3.show();
                    m410.A00 = alertDialogCreate3;
                    ldc = m410.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else if (interfaceC6696NRq instanceof N7P) {
                    M46 m411 = (M46) this.A00;
                    AbstractC1601L6u.A0H(m411).A1T("subscription_edited", new Bundle(0));
                    M46.A02(m411).A00(null);
                    ldc = m411.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else if (interfaceC6696NRq instanceof N7T) {
                    M46 m412 = (M46) this.A00;
                    LDC ldc2 = m412.A03;
                    if (ldc2 == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                    C5290Mle c5290Mle2 = (C5290Mle) ldc2.A08.getValue();
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putString("topic_id", ((N0Z) m412.A0D()).A08);
                    bundleA06.putString("cadence", c5290Mle2.A01.name());
                    bundleA06.putString("topic_name", c5290Mle2.A05);
                    bundleA06.putString("topic_emoji", c5290Mle2.A04);
                    Long l = c5290Mle2.A02;
                    if (l != null) {
                        bundleA06.putLong("delivery_time", l.longValue());
                    }
                    Long l2 = c5290Mle2.A03;
                    if (l2 != null) {
                        bundleA06.putLong("start_date_time", l2.longValue());
                    }
                    AbstractC1601L6u.A0H(m412).A1T("schedule_result", bundleA06);
                    M46.A02(m412).A00(null);
                    ldc = m412.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else {
                    if (!(interfaceC6696NRq instanceof N7N)) {
                        if (interfaceC6696NRq instanceof N7L) {
                            M46 m413 = (M46) this.A00;
                            Long l3 = ((N7L) interfaceC6696NRq).A00;
                            Context context7 = m413.getContext();
                            if (context7 != null) {
                                boolean zIs24HourFormat = DateFormat.is24HourFormat(context7);
                                Calendar calendar = Calendar.getInstance();
                                if (l3 != null) {
                                    calendar.setTimeInMillis(l3.longValue());
                                }
                                DatePickerDialog datePickerDialogA0B = Fv9.A0B(new C5360Mn6(context7, m413, calendar, zIs24HourFormat), context7, calendar);
                                datePickerDialogA0B.getDatePicker().setMinDate(Calendar.getInstance().getTimeInMillis());
                                datePickerDialogA0B.show();
                            }
                            ldc = m413.A03;
                            if (ldc == null) {
                                csz.A0x("viewModel");
                                throw 0S4.createAndThrow();
                            }
                        } else if (!(interfaceC6696NRq instanceof N7R)) {
                            throw 18k.A1A();
                        }
                        return Unit.INSTANCE;
                    }
                    M46 m414 = (M46) this.A00;
                    Long l4 = ((N7N) interfaceC6696NRq).A00;
                    Calendar calendar2 = Calendar.getInstance();
                    if (l4 != null) {
                        calendar2.setTimeInMillis(l4.longValue());
                    } else {
                        calendar2.set(11, 9);
                        calendar2.set(12, 0);
                    }
                    new TimePickerDialog(m414.requireContext(), new C5361Mn7(m414, 4), calendar2.get(11), calendar2.get(12), DateFormat.is24HourFormat(m414.requireContext())).show();
                    ldc = m414.A03;
                    if (ldc == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                }
                yoq = ldc.A05;
                obj2 = N7R.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 35:
                boolean z12 = ((C4765MbI) obj).A01;
                M44 m44 = (M44) this.A00;
                if (z12) {
                    Context contextRequireContext3 = m44.requireContext();
                    AlertDialog alertDialog12 = m44.A00;
                    if (alertDialog12 != null) {
                        alertDialog12.dismiss();
                    }
                    Number numberA11 = AbstractC1602L6v.A10(AbstractC1600L6t.A0r());
                    Context context8 = m44.getContext();
                    int i20 = (context8 == null || (resources2 = context8.getResources()) == null || (displayMetrics2 = resources2.getDisplayMetrics()) == null) ? 0 : (int) (16.0f * displayMetrics2.density);
                    Context context9 = m44.getContext();
                    int i21 = (context9 == null || (resources = context9.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0 : (int) (24.0f * displayMetrics.density);
                    ProgressBar progressBar2 = new ProgressBar(contextRequireContext3);
                    progressBar2.setIndeterminate(true);
                    progressBar2.setPadding(i20, i20, i20, i20);
                    TextView textView2 = new TextView(contextRequireContext3);
                    textView2.setText(contextRequireContext3.getString(2132039768));
                    textView2.setPadding(i20, i20, i20, i20);
                    LinearLayout linearLayoutA0G2 = AbstractC1601L6u.A0G(contextRequireContext3, 0);
                    linearLayoutA0G2.setGravity(16);
                    linearLayoutA0G2.setPadding(i21, i21, i21, i21);
                    linearLayoutA0G2.addView(progressBar2);
                    linearLayoutA0G2.addView(textView2);
                    alertDialogCreate = AbstractC1603L6w.A09(contextRequireContext3, numberA11).setView(linearLayoutA0G2).setCancelable(false).create();
                    alertDialogCreate.setCanceledOnTouchOutside(false);
                    alertDialogCreate.show();
                } else {
                    AlertDialog alertDialog13 = m44.A00;
                    if (alertDialog13 != null) {
                        alertDialog13.dismiss();
                    }
                    alertDialogCreate = null;
                }
                m44.A00 = alertDialogCreate;
                return Unit.INSTANCE;
            case 36:
                if (!(obj instanceof N7U)) {
                    if (obj instanceof N7V) {
                        MJT.A00 = null;
                        M44 m415 = (M44) this.A00;
                        0YG r8 = 18k.A0N(m415.requireActivity());
                        r8.A1T("subscriptions_created", new Bundle(0));
                        r8.A1T("subscriptions_list_refresh", new Bundle(0));
                        M44.A01(m415).A00(null);
                        ldb = m415.A02;
                        if (ldb == null) {
                            csz.A0x("viewModel");
                            throw 0S4.createAndThrow();
                        }
                    } else if (!(obj instanceof N7W)) {
                        throw 18k.A1A();
                    }
                    return Unit.INSTANCE;
                }
                M44 m416 = (M44) this.A00;
                View view5 = ((Fragment) m416).mView;
                if (view5 != null) {
                    new MZE().A00(null, view5, C6609NOg.A01(obj, 35));
                }
                ldb = m416.A02;
                if (ldb == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                yoq = ldb.A04;
                obj2 = N7W.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 37:
                if (obj instanceof N7X) {
                    C3909M3z c3909M3z = (C3909M3z) this.A00;
                    View view6 = ((Fragment) c3909M3z).mView;
                    if (view6 != null) {
                        new MZE().A00(null, view6, C6609NOg.A01(obj, 37));
                    }
                    topicSubscriptionsViewModel = c3909M3z.A00;
                    if (topicSubscriptionsViewModel == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                } else {
                    if (!(obj instanceof N7Y)) {
                        throw 18k.A1A();
                    }
                    topicSubscriptionsViewModel = ((C3909M3z) this.A00).A00;
                    if (topicSubscriptionsViewModel == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                }
                yoq = topicSubscriptionsViewModel.A04;
                obj2 = N7Y.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 38:
                if (obj instanceof N7X) {
                    c3903M3t = (C3903M3t) this.A00;
                    View view7 = ((Fragment) c3903M3t).mView;
                    if (view7 != null) {
                        new MZE().A00(null, view7, C6609NOg.A01(obj, 39));
                    }
                } else {
                    if (!(obj instanceof N7Y)) {
                        throw 18k.A1A();
                    }
                    c3903M3t = (C3903M3t) this.A00;
                }
                yoq = ((TopicSubscriptionsViewModel) c3903M3t.A00.getValue()).A04;
                obj2 = N7Y.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            case 39:
                C5338Mmi c5338Mmi = (C5338Mmi) obj;
                VoiceCardFragment voiceCardFragment = (VoiceCardFragment) this.A00;
                C5338Mmi c5338Mmi2 = voiceCardFragment.A00;
                boolean z13 = AbstractC4947MeH.A01(c5338Mmi.A08) && (c5338Mmi2 == null || !AbstractC4947MeH.A01(c5338Mmi2.A08));
                if (z13) {
                    z = true;
                    if (voiceCardFragment.A05) {
                        z = false;
                        if (z13) {
                            voiceCardFragment.A05 = false;
                        }
                    } else {
                        voiceCardFragment.A05 = false;
                    }
                } else {
                    z = false;
                    if (z13) {
                        voiceCardFragment.A05 = false;
                    }
                }
                csz.A0n(voiceCardFragment.A0F());
                195.A02(81950);
                if (18k.A1Y(1B2.A09(), 36321808278242630L) || 18k.A1Y(1B2.A09(), 36318707311851334L) || 18k.A1Y(1B2.A06(), 72340701102938937L)) {
                    if (z) {
                        r9 = (1wq) voiceCardFragment.A0C.getValue();
                        num = 0Rv.A01;
                        Context context10 = r9.A00;
                        if (1 - num.intValue() != 0) {
                            i = 2131951617;
                        } else {
                            i = 2131951618;
                        }
                        InputStream inputStreamOpenRawResource = context10.getResources().openRawResource(i);
                        csz.A0a(inputStreamOpenRawResource);
                        inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, 1Hf.A05);
                        if (!(inputStreamReader instanceof BufferedReader)) {
                            inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                        }
                        try {
                            String strA00 = 1Hg.A00(inputStreamReader);
                            inputStreamReader.close();
                            JSONObject jSONObject = new JSONObject(strA00);
                            jSONArray = jSONObject.getJSONArray("timings");
                            length = jSONArray.length();
                            jArr = new long[length];
                            for (i3 = 0; i3 < length; i3++) {
                                jArr[i3] = jSONArray.getLong(i3);
                            }
                            jSONArray2 = jSONObject.getJSONArray("amplitudes");
                            length2 = jSONArray2.length();
                            iArr = new int[length2];
                            for (i2 = 0; i2 < length2; i2++) {
                                iArr[i2] = jSONArray2.getInt(i2);
                            }
                            vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
                            if (vibrationEffectCreateWaveform != null) {
                                ((Vibrator) r9.A01.getValue()).vibrate(vibrationEffectCreateWaveform);
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                ct0.A00(inputStreamReader, th2);
                                throw th3;
                            }
                        }
                    } else {
                        if (csz.areEqual(c5338Mmi2 != null ? c5338Mmi2.A08 : null, C3912M4c.A00) && !csz.areEqual(c5338Mmi.A08, c5338Mmi2.A08)) {
                            r9 = (1wq) voiceCardFragment.A0C.getValue();
                            num = 0Rv.A01;
                        } else if (!AbstractC4947MeH.A01(c5338Mmi.A08) && c5338Mmi2 != null && AbstractC4947MeH.A01(c5338Mmi2.A08)) {
                            r9 = (1wq) voiceCardFragment.A0C.getValue();
                            num = 0Rv.A0C;
                        }
                        Context context11 = r9.A00;
                        if (1 - num.intValue() != 0) {
                            i = 2131951617;
                        } else {
                            i = 2131951618;
                        }
                        InputStream inputStreamOpenRawResource2 = context11.getResources().openRawResource(i);
                        csz.A0a(inputStreamOpenRawResource2);
                        inputStreamReader = new InputStreamReader(inputStreamOpenRawResource2, 1Hf.A05);
                        if (!(inputStreamReader instanceof BufferedReader)) {
                            inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                        }
                        String strA01 = 1Hg.A00(inputStreamReader);
                        inputStreamReader.close();
                        JSONObject jSONObject2 = new JSONObject(strA01);
                        jSONArray = jSONObject2.getJSONArray("timings");
                        length = jSONArray.length();
                        jArr = new long[length];
                        while (i3 < length) {
                            jArr[i3] = jSONArray.getLong(i3);
                        }
                        jSONArray2 = jSONObject2.getJSONArray("amplitudes");
                        length2 = jSONArray2.length();
                        iArr = new int[length2];
                        while (i2 < length2) {
                            iArr[i2] = jSONArray2.getInt(i2);
                        }
                        vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
                        if (vibrationEffectCreateWaveform != null) {
                            ((Vibrator) r9.A01.getValue()).vibrate(vibrationEffectCreateWaveform);
                        }
                    }
                }
                boolean z14 = AbstractC4947MeH.A01(c5338Mmi.A08) && (c5338Mmi2 == null || !AbstractC4947MeH.A01(c5338Mmi2.A08));
                if (z14) {
                    z2 = true;
                    if (voiceCardFragment.A06) {
                        z2 = false;
                        if (z14) {
                            voiceCardFragment.A06 = false;
                        }
                    } else {
                        voiceCardFragment.A06 = false;
                    }
                } else {
                    z2 = false;
                    if (z14) {
                        voiceCardFragment.A06 = false;
                    }
                }
                AbstractC1602L6v.A1L(voiceCardFragment);
                boolean z15 = false;
                if (18k.A1Y(1B2.A09(), 36321808278242630L) || 18k.A1Y(1B2.A09(), 36318707312375627L) || (18k.A1Y(1B2.A06(), 72340701103070011L) && !18k.A1Y(1B2.A06(), 72341169255751791L))) {
                    z15 = true;
                }
                if (z15) {
                    if (z2) {
                        mjl = MA8.A00;
                    } else if (!AbstractC4947MeH.A01(c5338Mmi.A08) && c5338Mmi2 != null && AbstractC4947MeH.A01(c5338Mmi2.A08)) {
                        mjl = MA9.A00;
                    }
                    C5212Mjo.A00(mjl, N0U.A00(voiceCardFragment));
                }
                voiceCardFragment.A00 = c5338Mmi;
                return Unit.INSTANCE;
            case 40:
                AbstractC4520MSx abstractC4520MSx = (AbstractC4520MSx) obj;
                Function1 function1A00 = N0U.A00((AbstractC1735LCe) this.A00);
                csz.A0n(abstractC4520MSx);
                MA2 ma2 = new MA2();
                ma2.A00 = abstractC4520MSx;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5212Mjo.A00(ma2, function1A00);
                return Unit.INSTANCE;
            case 41:
                VoiceCardFragment voiceCardFragment2 = (VoiceCardFragment) this.A00;
                if (obj != 6VF.A04 && obj != 6VF.A05) {
                    VoiceCardFragment.A02(voiceCardFragment2).A0A();
                }
                return Unit.INSTANCE;
            case 42:
                09m r10 = (09m) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                if (obj == MCO.COMPLETED) {
                    r10.A1P();
                }
                return Unit.INSTANCE;
            case 43:
                C5111MhB c5111MhB = (C5111MhB) obj;
                ldm = (LDM) this.A00;
                MJE mje3 = c5111MhB.A00;
                Boolean bool = c5111MhB.A01;
                if (mje3 instanceof M9K) {
                    if (bool == null || bool.booleanValue()) {
                        if (ldm.A0B) {
                            LDM.A01(ldm);
                        } else {
                            1G9.A07(new NHo(ldm, (5Bx) null, 31), ViewModelKt.getViewModelScope(ldm));
                        }
                        Dhh.A1I(ldm.A07, MCO.NUX_PREVIOUSLY_ACCEPTED);
                    } else {
                        LDM.A00(ldm);
                    }
                    ldm.A03.EBE(ldm.A01, true);
                } else if (mje3 instanceof M9N) {
                    Dhh.A1I(ldm.A07, MCO.NUX_DECLINED);
                    ldm.A03.EBE(ldm.A01, false);
                    LDM.A00(ldm);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                ldm = (LDM) this.A00;
                if (obj != EnumC4089MBj.STARTED) {
                    if (obj == EnumC4089MBj.SELECTED) {
                        yoq2 = ldm.A07;
                        mco = MCO.VOICE_SELECTOR_SELECTED;
                    } else {
                        if (obj == EnumC4089MBj.SKIPPED) {
                            yoq2 = ldm.A07;
                            mco = MCO.VOICE_SELECTOR_SKIPPED;
                        }
                        LDM.A00(ldm);
                    }
                    Dhh.A1I(yoq2, mco);
                    LDM.A00(ldm);
                }
                return Unit.INSTANCE;
            case 45:
                C4014M8l c4014M8l = (C4014M8l) this.A00;
                MJE mje4 = ((C5111MhB) obj).A00;
                if (mje4 instanceof M9L) {
                    Context contextRequireContext4 = c4014M8l.requireContext();
                    InterfaceC6707NSb interfaceC6707NSb = ((N0L) c4014M8l.A0D()).A00.A00;
                    M95 m95 = ((N0L) c4014M8l.A0D()).A00;
                    WriteWithAICreationViewModel writeWithAICreationViewModel = c4014M8l.A05;
                    if (writeWithAICreationViewModel == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    C4846Mcd c4846Mcd = writeWithAICreationViewModel.A06;
                    MUZ.A00(contextRequireContext4, interfaceC6707NSb, c4846Mcd.A0G ? EnumC4132MDb.WRITE_WITH_AI_MMLLM : c4846Mcd.A0F ? EnumC4132MDb.WRITE_WITH_AI_E2EE : EnumC4132MDb.WRITE_WITH_AI, m95, C6609NOg.A01(c4014M8l, 69));
                } else if (mje4 instanceof M9K) {
                    C4014M8l.A03(c4014M8l);
                } else {
                    abstractC3907M3xA01 = c4014M8l;
                    if (mje4 instanceof M9N) {
                        abstractC3907M3xA01.A0O(null);
                    }
                }
                return Unit.INSTANCE;
            case 46:
                AbstractC3907M3x abstractC3907M3x3 = (AbstractC3907M3x) this.A00;
                abstractC3907M3x3.A0N(C5341Mml.A00(null, null, abstractC3907M3x3.A0K(), null, (C5341Mml) obj, null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false));
                return Unit.INSTANCE;
            case 47:
                InterfaceC6701NRv interfaceC6701NRv = (InterfaceC6701NRv) obj;
                C4014M8l c4014M8l2 = (C4014M8l) this.A00;
                if (interfaceC6701NRv instanceof C6227N7f) {
                    c4014M8l2.A0O(null);
                    WriteWithAICreationViewModel writeWithAICreationViewModel2 = c4014M8l2.A05;
                    if (writeWithAICreationViewModel2 == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    writeWithAICreationViewModel2.A0E(C6609NOg.A01(c4014M8l2, 70), NMD.A00(c4014M8l2, 40));
                } else if (interfaceC6701NRv instanceof C6226N7e) {
                    C5114MhE c5114MhE = ((C6226N7e) interfaceC6701NRv).A00;
                    String string6 = c5114MhE.A00;
                    boolean z16 = c5114MhE.A01;
                    if (string6 == null) {
                        string6 = c4014M8l2.requireContext().getString(2132029973);
                    }
                    EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
                    NMD nmdA00 = null;
                    if (z16) {
                        string = c4014M8l2.requireContext().getString(2132029974);
                        nmdA00 = NMD.A00(c4014M8l2, 45);
                    } else {
                        string = null;
                    }
                    C6024MzY c6024MzYA0J5 = c4014M8l2.A0J();
                    if (c6024MzYA0J5 != null && (view = c6024MzYA0J5.getView()) != null) {
                        new MZE().A00(null, view, new NOQ(enumC4097MBr, nmdA00, string6, string, 3));
                    }
                }
                WriteWithAICreationViewModel writeWithAICreationViewModel3 = c4014M8l2.A05;
                if (writeWithAICreationViewModel3 == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                yoq = writeWithAICreationViewModel3.A08;
                obj2 = C6228N7g.A00;
                yoq.Fpa(obj2);
                return Unit.INSTANCE;
            default:
                interfaceC6689NRj = (InterfaceC6689NRj) obj;
                C4014M8l c4014M8l3 = (C4014M8l) this.A00;
                c5088Mgn = (C5088Mgn) c4014M8l3.A07.getValue();
                C6024MzY c6024MzYA0J6 = c4014M8l3.A0J();
                view2 = c6024MzYA0J6 != null ? c6024MzYA0J6.getView() : null;
                function0A03 = NMD.A00(c4014M8l3, 41);
                function0A04 = NMD.A00(c4014M8l3, 42);
                function0A05 = NMD.A00(c4014M8l3, 43);
                function0A06 = NMD.A00(c4014M8l3, 44);
                C5088Mgn.A00(view2, c5088Mgn, interfaceC6689NRj, function0A03, function0A04, function0A05, function0A06);
                return Unit.INSTANCE;
        }
    }
}
