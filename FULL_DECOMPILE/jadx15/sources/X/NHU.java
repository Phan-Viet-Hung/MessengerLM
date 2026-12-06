package X;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.viewer.SelfStatusViewerDelegateKt;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTask;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHU extends Vuz implements fum {
    public final int $t;
    public int A00;
    public long A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHU(LCn lCn, 5Bx r3) {
        super(2, r3);
        this.$t = 8;
        this.A02 = lCn;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        long j;
        int i;
        switch (this.$t) {
            case 0:
                j = this.A01;
                obj2 = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                j = this.A01;
                obj2 = this.A02;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                j = this.A01;
                obj2 = this.A02;
                i = 2;
                break;
            case 3:
                obj2 = this.A02;
                j = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A02;
                j = this.A01;
                i = 4;
                break;
            case 5:
                j = this.A01;
                obj2 = this.A02;
                i = 5;
                break;
            case 6:
                j = this.A01;
                obj2 = this.A02;
                i = 6;
                break;
            case 7:
                obj2 = this.A02;
                j = this.A01;
                i = 7;
                break;
            case 8:
                NHU nhu = new NHU((LCn) this.A02, r10);
                nhu.A01 = 001.A04(obj);
                return nhu;
            default:
                obj2 = this.A02;
                j = this.A01;
                i = 9;
                break;
        }
        return new NHU(obj2, r10, i, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r1;
        if (8 - this.$t != 0) {
            r1 = 18k.A1C(obj2, obj, this);
        } else {
            r1 = create(Long.valueOf(001.A04(obj)), (5Bx) obj2);
        }
        return ((NHU) r1).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:109:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:133:0x026e  */
    /* JADX WARN: Code duplicated, block: B:150:0x02cd A[PHI: r12
      0x02cd: PHI (r12v1 java.lang.Comparable) = (r12v0 java.lang.Comparable), (r12v3 java.lang.Comparable) binds: [B:142:0x02a5, B:144:0x02b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        C4810Mc2 c4810Mc2;
        long jA04;
        C2422Lbj c2422LbjA04;
        boolean z;
        boolean z2;
        InterfaceC6671NQq interfaceC6671NQq;
        1HI r4;
        Object objA00;
        Object objA06 = obj;
        switch (this.$t) {
            case 0:
                1HI r5 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA06);
                } else {
                    04M.A01(objA06);
                    long j = this.A01;
                    this.A00 = 1;
                    if (1yl.A01(this, j) == r5) {
                        return r5;
                    }
                }
                C4654MYc c4654MYc = (C4654MYc) this.A02;
                5TU r0 = c4654MYc.A00;
                if (r0 != null) {
                    r0.stop();
                }
                5TU r1 = c4654MYc.A00;
                if (r1 != null) {
                    r1.A01(0);
                }
                5TU r2 = c4654MYc.A00;
                if (r2 != null) {
                    r2.start();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r6 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA06);
                } else {
                    04M.A01(objA06);
                    long j2 = this.A01;
                    this.A00 = 1;
                    if (1yl.A01(this, j2) == r6) {
                        return r6;
                    }
                }
                C1731LCa c1731LCa = (C1731LCa) this.A02;
                float f = NestedScrollView.A0T;
                c1731LCa.A0L.post(new RunnableC6247N8a(c1731LCa));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r7 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA06);
                } else {
                    04M.A01(objA06);
                    long j3 = this.A01;
                    this.A00 = 1;
                    if (1yl.A01(this, j3) == r7) {
                        return r7;
                    }
                }
                6D8 r3 = (6D8) this.A02;
                if (r3 != null) {
                    r3.stop();
                }
                if (r3 != null) {
                    r3.FcU(0.0f);
                }
                if (r3 != null) {
                    r3.FL5();
                }
                if (r3 != null) {
                    r3.A09(new C2348LaX(4));
                }
                return Unit.INSTANCE;
            case 3:
                1HI r8 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        04M.A01(objA06);
                    } else {
                        04M.A01(objA06);
                        C1791LFi c1791LFi = (C1791LFi) this.A02;
                        CallerContext callerContext = C1791LFi.A0x;
                        NotesSettingsCreationController notesSettingsCreationController = c1791LFi.A0A;
                        if (notesSettingsCreationController == null) {
                            AbstractC1600L6t.A17();
                            throw 0S4.createAndThrow();
                        }
                        this.A00 = 1;
                        objA06 = notesSettingsCreationController.A07(this);
                        if (objA06 == r8) {
                            return r8;
                        }
                    }
                    interfaceC6671NQq = (InterfaceC6671NQq) objA06;
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    0sS.A0H(C1791LFi.__redex_internal_original_name, "Failed fetching Custom audience list", e);
                    interfaceC6671NQq = C5841MwP.A00;
                }
                StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06((C1791LFi) this.A02);
                long j4 = this.A01;
                csz.A0q(interfaceC6671NQq, 1);
                C4692MZz c4692MZz = statusComposerViewModelA06.A0o;
                if (j4 == c4692MZz.A00) {
                    Yoq yoq = c4692MZz.A03;
                    C2523Ldq.A02((C2523Ldq) yoq.getValue(), interfaceC6671NQq, yoq, 1015);
                }
                return Unit.INSTANCE;
            case 4:
                1HI r9 = 1HI.A02;
                try {
                    if (this.A00 == 0) {
                        04M.A01(objA06);
                        C1791LFi c1791LFi2 = (C1791LFi) this.A02;
                        CallerContext callerContext2 = C1791LFi.A0x;
                        NotesSettingsCreationController notesSettingsCreationController2 = c1791LFi2.A0A;
                        if (notesSettingsCreationController2 == null) {
                            csz.A0x("notesSettingsCreationController");
                        } else {
                            Context context = c1791LFi2.A00;
                            if (context == null) {
                                csz.A0x("context");
                            } else {
                                this.A00 = 1;
                                objA06 = notesSettingsCreationController2.A06(context, this, true);
                                if (objA06 == r9) {
                                    return r9;
                                }
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    04M.A01(objA06);
                    c2422LbjA04 = (C2422Lbj) objA06;
                } catch (Exception e2) {
                    if (e2 instanceof CancellationException) {
                        throw e2;
                    }
                    0sS.A0H(C1791LFi.__redex_internal_original_name, "Failed getting note settings", e2);
                    C1791LFi c1791LFi3 = (C1791LFi) this.A02;
                    CallerContext callerContext3 = C1791LFi.A0x;
                    NotesSettingsCreationController notesSettingsCreationController3 = c1791LFi3.A0A;
                    if (notesSettingsCreationController3 == null) {
                        csz.A0x("notesSettingsCreationController");
                    } else {
                        Context context2 = c1791LFi3.A00;
                        if (context2 == null) {
                            csz.A0x("context");
                        } else {
                            c2422LbjA04 = notesSettingsCreationController3.A04(context2, true);
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                C1791LFi c1791LFi4 = (C1791LFi) this.A02;
                List listA08 = C1791LFi.A08(c1791LFi4);
                StatusComposerViewModel statusComposerViewModelA07 = C1791LFi.A06(c1791LFi4);
                long j5 = this.A01;
                NotesAudienceControlType notesAudienceControlType = c2422LbjA04.A01;
                C2425Lbm c2425LbmA00 = null;
                if (notesAudienceControlType != null) {
                    NotesSettingsCreationController notesSettingsCreationController4 = c1791LFi4.A0A;
                    if (notesSettingsCreationController4 == null) {
                        csz.A0x("notesSettingsCreationController");
                        throw 0S4.createAndThrow();
                    }
                    c2425LbmA00 = MS9.A00(notesAudienceControlType, notesSettingsCreationController4, c2422LbjA04.A02);
                }
                NotesAudienceControlType notesAudienceControlType2 = c2422LbjA04.A01;
                if (notesAudienceControlType2 != null) {
                    z = listA08.contains(notesAudienceControlType2);
                }
                csz.A0f(listA08);
                C4692MZz c4692MZz2 = statusComposerViewModelA07.A0o;
                Yoq yoq2 = c4692MZz2.A03;
                C2523Ldq c2523Ldq = (C2523Ldq) yoq2.getValue();
                long j6 = c2523Ldq.A00;
                if (j6 != j5) {
                    z2 = false;
                } else {
                    c4692MZz2.A02 = null;
                    List listA1O = QJb.A1O(listA08);
                    z2 = true;
                    InterfaceC6667NQm interfaceC6667NQm = c2523Ldq.A01;
                    InterfaceC6671NQq interfaceC6671NQq2 = c2523Ldq.A04;
                    boolean z3 = c2523Ldq.A08;
                    7Bs.A17(1, listA1O, interfaceC6667NQm, interfaceC6671NQq2);
                    Dhg.A1K(yoq2, (Object) null, new C2523Ldq(interfaceC6667NQm, null, c2425LbmA00, interfaceC6671NQq2, listA1O, j6, false, z, true, z3));
                }
                if (z2) {
                    C2524Lds c2524Lds = c1791LFi4.A09;
                    if (c2524Lds == null) {
                        AbstractC1600L6t.A1E();
                        throw 0S4.createAndThrow();
                    }
                    C1791LFi.A0H(C2524Lds.A03(c2524Lds, c2422LbjA04, null, null, null, null, 65534, false, false, false, false), c1791LFi4);
                }
                return Unit.INSTANCE;
            case 5:
                r4 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA06);
                    long j7 = this.A01;
                    C5843MwR c5843MwR = (C5843MwR) this.A02;
                    NKM nkm = new NKM(18k.A0q(c5843MwR.A0P), 6);
                    C6559NMh c6559NMhA02 = C6559NMh.A02(c5843MwR, 160);
                    C6611NOi c6611NOiA03 = C6611NOi.A03(c5843MwR, 101);
                    this.A00 = 1;
                    objA00 = SelfStatusViewerDelegateKt.A00(this, c6559NMhA02, c6611NOiA03, nkm, j7);
                    if (objA00 == r4) {
                        return r4;
                    }
                } else {
                    04M.A01(objA06);
                }
                return Unit.INSTANCE;
            case 6:
                1HI r10 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA06);
                } else {
                    04M.A01(objA06);
                    long j8 = this.A01;
                    this.A00 = 1;
                    if (1yl.A01(this, j8) == r10) {
                        return r10;
                    }
                }
                ((AppDrivenAudioTask) this.A02).run();
                return Unit.INSTANCE;
            case 7:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA06);
                ((Function1) this.A02).invoke(7Br.A0w(this.A01));
                return Unit.INSTANCE;
            case 8:
                long j9 = this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA06);
                LCn lCn = (LCn) this.A02;
                long j10 = lCn.A01;
                long j11 = lCn.A00;
                if (j10 <= j11) {
                    Yoq yoq3 = lCn.A09;
                    do {
                        value = yoq3.getValue();
                        c4810Mc2 = (C4810Mc2) value;
                        4Dg r13 = new 4Dg(j10, j11);
                        if (r13.isEmpty()) {
                            StringBuilder sbA0t = 001.A0t(r13, 18j.A00(1187));
                            sbA0t.append('.');
                            throw 001.A0O(sbA0t.toString());
                        }
                        Comparable comparableD6N = r13.D6N();
                        if (j9 >= 001.A04(comparableD6N)) {
                            comparableD6N = r13.Bbl();
                            if (j9 <= 001.A04(comparableD6N)) {
                                jA04 = j9;
                            } else {
                                jA04 = 001.A04(comparableD6N);
                            }
                        } else {
                            jA04 = 001.A04(comparableD6N);
                        }
                    } while (!yoq3.AYl(value, C4810Mc2.A00(c4810Mc2.A04, c4810Mc2.A01, c4810Mc2.A00, c4810Mc2.A02, jA04, c4810Mc2.A05)));
                }
                return Unit.INSTANCE;
            default:
                r4 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA06);
                    Fuj fuj = ((LCn) this.A02).A08;
                    Long lA0w = 7Br.A0w(this.A01);
                    this.A00 = 1;
                    objA00 = fuj.emit(lA0w, this);
                    if (objA00 == r4) {
                        return r4;
                    }
                } else {
                    04M.A01(objA06);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NHU(Object obj, 5Bx r3, int i, long j) {
        super(2, r3);
        this.$t = i;
        this.A01 = j;
        this.A02 = obj;
    }
}
