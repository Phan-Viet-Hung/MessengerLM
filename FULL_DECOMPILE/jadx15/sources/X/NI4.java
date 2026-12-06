package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.repository.archive.MsgrQuicksnapArchiveRepositoryImpl;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI4 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI4(C4672MYu c4672MYu, 5Bx r3) {
        super(2, r3);
        this.$t = 3;
        this.A04 = c4672MYu;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        switch (this.$t) {
            case 0:
                return new NI4(this.A02, this.A04, r13, 0, this.A01, this.A05);
            case TonePalette.NEUTRAL /* 1 */:
                return new NI4((ThreadKey) this.A03, (InterfaceC6707NSb) this.A02, r13, this.A05);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NI4 ni4 = new NI4(this.A02, this.A04, r13, 2, this.A01, this.A05);
                ni4.A03 = obj;
                return ni4;
            case 3:
                return new NI4((C4672MYu) this.A04, r13);
            default:
                return new NI4((LifecycleOwner) this.A02, (LDY) this.A04, r13, (Function1) this.A03, this.A01, this.A05);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NI4 ni4;
        if (3 - this.$t != 0) {
            ni4 = (NI4) 18k.A1C(obj2, obj, this);
        } else {
            ni4 = new NI4((C4672MYu) this.A04, (5Bx) obj2);
        }
        return ni4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invokeSuspend(Object obj) throws 0S4, 0Up {
        InterfaceC6768NUp interfaceC6768NUpDg4;
        ImmutableList immutableListCuq;
        InterfaceC6767NUo interfaceC6767NUo;
        boolean z;
        long j;
        Number numberA0A;
        RHT rht;
        boolean z2;
        Object value;
        M4Y m4y;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                1HI r1 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(objA01);
                    FbUserSession fbUserSession = ((GeneratedThemeCreationFragment) this.A04).A05;
                    if (fbUserSession == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    JTn jTn = (JTn) 1DJ.A06(fbUserSession, 100350);
                    long j2 = this.A01;
                    Long lA0w = 7Br.A0w(19I.A00(((GeneratedThemeCreationFragment) this.A04).A0p));
                    Long lA0w2 = 7Br.A0w(19I.A00(((GeneratedThemeCreationFragment) this.A04).A0p) - 1752174000000L);
                    Integer numA0v = 7Br.A0v(50);
                    this.A03 = null;
                    this.A00 = 1;
                    objA01 = jTn.A00(numA0v, lA0w, lA0w2, 50, j2);
                    if (objA01 == r1) {
                        return r1;
                    }
                } else if (i != 1) {
                    04M.A01(objA01);
                } else {
                    04M.A01(objA01);
                }
                C6359NCi c6359NCi = new C6359NCi((View) this.A02, (GeneratedThemeCreationFragment) this.A04, this.A01, this.A05);
                this.A03 = null;
                this.A00 = 2;
                if (((Scg) objA01).collect(c6359NCi, this) == r1) {
                    return r1;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r2 = 1HI.A02;
                int i2 = this.A00;
                boolean zDBa = false;
                if (i2 == 0) {
                    04M.A01(objA01);
                    try {
                        long jA13 = ((ThreadKey) this.A03).A13();
                        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                        graphQlQueryParamSetA0Q.A01(new 1bk(Collections.singletonList(String.valueOf(jA13)), 190, this.A05), "params");
                        1dx r7 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2177LUs.class, "OpaliteToggleMutation", (String) null, (String) null, "fbandroid", C6482NJh.A00, -1790577253, 0, 3298054954L, 3298054954L, false));
                        5tF r3 = AbstractC1601L6u.A0N((InterfaceC6707NSb) this.A02);
                        this.A04 = null;
                        this.A01 = jA13;
                        this.A00 = 1;
                        objA01 = 8Fl.A01(r3, r7, this);
                        if (objA01 == r2) {
                            return r2;
                        }
                    } catch (IllegalStateException e) {
                        0sS.A0H("OpaliteService", 002.A0N("OpaliteToggleMutation skipped: invalid thread id for key ", this.A03), e);
                        return false;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                afs afsVar = (afs) objA01;
                if (afsVar instanceof 8Jm) {
                    InterfaceC6769NUq interfaceC6769NUq = (InterfaceC6769NUq) HqD.A0n(afsVar);
                    if (interfaceC6769NUq != null && (interfaceC6768NUpDg4 = interfaceC6769NUq.Dg4()) != null && (immutableListCuq = interfaceC6768NUpDg4.Cuq()) != null && (interfaceC6767NUo = (InterfaceC6767NUo) QJb.A0y(immutableListCuq)) != null) {
                        zDBa = interfaceC6767NUo.DBa();
                    }
                } else {
                    if (!(afsVar instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    0sS.A0H("OpaliteService", "OpaliteToggleMutation failed", (Throwable) ((M4F) afsVar).A00);
                }
                return Boolean.valueOf(zDBa);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                5zU r6 = (5zU) this.A03;
                1HI r4 = 1HI.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    04M.A01(objA01);
                    5Jf r5 = (5Jf) this.A02;
                    if (r5 != null) {
                        this.A03 = r6;
                        this.A00 = 1;
                        if (r5.E80(this) == r4) {
                            return r4;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                MsgrQuicksnapArchiveRepositoryImpl msgrQuicksnapArchiveRepositoryImpl = (MsgrQuicksnapArchiveRepositoryImpl) this.A04;
                synchronized (msgrQuicksnapArchiveRepositoryImpl) {
                    if (msgrQuicksnapArchiveRepositoryImpl.A0P == r6.getCoroutineContext().get(5Jf.A00)) {
                        msgrQuicksnapArchiveRepositoryImpl.A0P = null;
                    }
                    rht = msgrQuicksnapArchiveRepositoryImpl.A0G;
                    z2 = msgrQuicksnapArchiveRepositoryImpl.A0b;
                }
                MsgrQuicksnapArchiveRepositoryImpl.A07((MsgrQuicksnapArchiveRepositoryImpl) this.A04, rht, 7Br.A0w(this.A01), (String) null, this.A05, z2);
                break;
            case 3:
                1HI r8 = 1HI.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    04M.A01(objA01);
                    C4496MRw c4496MRw = NotePromptActionSheetFragment.A01;
                    C4672MYu c4672MYu = (C4672MYu) this.A04;
                    z = c4672MYu.A09;
                    NotePrompt notePrompt = c4672MYu.A06;
                    j = notePrompt.A03;
                    String str = notePrompt.A06.A18;
                    csz.A0a(str);
                    numberA0A = 39F.A0A(str);
                    C4672MYu c4672MYu2 = (C4672MYu) this.A04;
                    Context context = c4672MYu2.A00;
                    User user = c4672MYu2.A06.A06;
                    this.A02 = c4496MRw;
                    this.A03 = numberA0A;
                    this.A05 = z;
                    this.A01 = j;
                    this.A00 = 1;
                    190.A03(100286);
                    objA01 = 4li.A00(Orr.A00(new Hsi(context).A04(c4672MYu2.A03, user, false)), this);
                    if (objA01 == r8) {
                        return r8;
                    }
                } else {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    j = this.A01;
                    z = this.A05;
                    numberA0A = (Number) this.A03;
                    04M.A01(objA01);
                }
                ThreadKey threadKey = (ThreadKey) objA01;
                csz.A0g(threadKey);
                NotePromptActionSheetFragment notePromptActionSheetFragment = new NotePromptActionSheetFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putBoolean("is_prompt_owner", z);
                bundleA06.putLong("prompt_id", j);
                if (numberA0A != null) {
                    bundleA06.putLong("owner_id", numberA0A.longValue());
                }
                bundleA06.putParcelable("thread_key", new OpaqueParcelable(threadKey));
                notePromptActionSheetFragment.setArguments(bundleA06);
                0YG r9 = ((C4672MYu) this.A04).A01;
                csz.A0n(r9);
                if (r9.A0a("NotePromptActionSheetFragment") == null) {
                    notePromptActionSheetFragment.A1L(r9, "NotePromptActionSheetFragment");
                }
                break;
            default:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                LDY ldy = (LDY) this.A04;
                long j3 = this.A01;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A02;
                Function1 function1 = (Function1) this.A03;
                boolean z3 = this.A05;
                long j4 = LDY.A0w;
                C4679MZf c4679MZf = ldy.A0H;
                if (c4679MZf != null) {
                    c4679MZf.A00((short) 3);
                }
                Yoq yoq = ldy.A0c;
                do {
                    value = yoq.getValue();
                    Integer num = 0Rv.A0Y;
                    m4y = new M4Y();
                    m4y.A00 = num;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, m4y, null, null, (C5338Mmi) value, null, null, null, LDY.A00(lifecycleOwner, ldy, function1, j3, z3), null, null, null, null, null, null, null, null, null, null, 0, -193, 2047, false, false, false, false, false, false, false, false, false, false)));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI4(Object obj, Object obj2, 5Bx r4, int i, long j, boolean z) {
        super(2, r4);
        this.$t = i;
        this.A04 = obj2;
        this.A01 = j;
        this.A05 = z;
        this.A02 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI4(ThreadKey threadKey, InterfaceC6707NSb interfaceC6707NSb, 5Bx r4, boolean z) {
        super(2, r4);
        this.$t = 1;
        this.A03 = threadKey;
        this.A05 = z;
        this.A02 = interfaceC6707NSb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI4(LifecycleOwner lifecycleOwner, LDY ldy, 5Bx r4, Function1 function1, long j, boolean z) {
        super(2, r4);
        this.$t = 4;
        this.A04 = ldy;
        this.A01 = j;
        this.A02 = lifecycleOwner;
        this.A03 = function1;
        this.A05 = z;
    }
}
