package com.facebook.messaging.msys.thread.xma.statusreply.ctahandler;

import X.04M;
import X.0qG;
import X.18j;
import X.18k;
import X.19I;
import X.1DJ;
import X.1G5;
import X.1HI;
import X.2Sn;
import X.2Sp;
import X.3lM;
import X.4HW;
import X.4li;
import X.5Bx;
import X.5KX;
import X.7Br;
import X.Ay6;
import X.Bxf;
import X.C2470Lce;
import X.C5326MmW;
import X.C8O;
import X.GFF;
import X.HqO;
import X.InterfaceC0618Kmj;
import X.Iro;
import X.KMD;
import X.KME;
import X.KMF;
import X.Skh;
import X.UAF;
import X.Vuz;
import X.csz;
import X.fum;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.msys.thread.xma.statusreply.ctahandler.StatusReplyClickHandler$onClick$1", f = "StatusReplyClickHandler.kt", l = {122, 199}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusReplyClickHandler$onClick$1 extends Vuz implements fum {
    public final /* synthetic */ Context $c;
    public final /* synthetic */ 5KX $contentViewManager;
    public final /* synthetic */ FragmentActivity $fragmentActivity;
    public final /* synthetic */ boolean $isHostedInChatHeads;
    public final /* synthetic */ GFF $metadata;
    public final /* synthetic */ long $tapMs;
    public final /* synthetic */ View $view;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ Ay6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusReplyClickHandler$onClick$1(Context context, View view, FragmentActivity fragmentActivity, 5KX r5, Ay6 ay6, GFF gff, 5Bx r8, long j, boolean z) {
        super(2, r8);
        this.this$0 = ay6;
        this.$metadata = gff;
        this.$c = context;
        this.$isHostedInChatHeads = z;
        this.$fragmentActivity = fragmentActivity;
        this.$view = view;
        this.$contentViewManager = r5;
        this.$tapMs = j;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Ay6 ay6 = this.this$0;
        GFF gff = this.$metadata;
        Context context = this.$c;
        boolean z = this.$isHostedInChatHeads;
        return new StatusReplyClickHandler$onClick$1(context, this.$view, this.$fragmentActivity, this.$contentViewManager, ay6, gff, r13, this.$tapMs, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Unit unit;
        long jLongValue;
        1G5 r13;
        C2470Lce c2470Lce;
        Note note;
        FragmentActivity fragmentActivity;
        Object objA00 = obj;
        1HI r1 = 1HI.A02;
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    jLongValue = this.J$0;
                    r13 = (1G5) this.L$1;
                    04M.A01(objA00);
                } else {
                    if (i != 2) {
                        throw 18k.A0i();
                    }
                    fragmentActivity = (FragmentActivity) this.L$5;
                    note = (Note) this.L$4;
                    c2470Lce = (C2470Lce) this.L$3;
                    04M.A01(objA00);
                }
                User user = (User) objA00;
                if (!fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                    unit = Unit.INSTANCE;
                    this.this$0.A0C.set(false);
                    return unit;
                }
                String strValueOf = String.valueOf(note.A06);
                Ay6 ay6 = this.this$0;
                Ay6.A01(this.$view, fragmentActivity, this.$contentViewManager, ay6, note, c2470Lce, user, strValueOf.equals(ay6.A02.A02));
                this.this$0.A0C.set(false);
                return Unit.INSTANCE;
            }
            04M.A01(objA00);
            NotesRepository notesRepository = (NotesRepository) 1DJ.A06(this.this$0.A02, 98896);
            Long lA1S = Skh.A1S(this.$metadata.A01);
            if (lA1S != null) {
                jLongValue = lA1S.longValue();
                r13 = 7Br.A1D();
                Ay6 ay7 = this.this$0;
                C8O c8o = new C8O(3, jLongValue, ay7, notesRepository, this.$metadata);
                HqO hqOA0G = HqO.A0G(ay7, 59);
                StatusReplyClickHandler$onClick$1$resolution$3 statusReplyClickHandler$onClick$1$resolution$3 = new StatusReplyClickHandler$onClick$1$resolution$3(this.$c, ay7, notesRepository, null, r13, jLongValue);
                long jBXy = (long) (19I.A0A(this.this$0.A07).BXy(37162406392234491L) * 1000.0d);
                0qG r16 = (0qG) 19I.A0F(this.this$0.A03);
                Bxf bxf = new Bxf(this.this$0, 2);
                this.L$0 = null;
                this.L$1 = r13;
                this.J$0 = jLongValue;
                this.label = 1;
                objA00 = StatusReplyClickHandlerKt.A00(r16, this, c8o, hqOA0G, statusReplyClickHandler$onClick$1$resolution$3, bxf, jBXy);
                if (objA00 == r1) {
                    return r1;
                }
            } else {
                unit = Unit.INSTANCE;
            }
            this.this$0.A0C.set(false);
            return unit;
            Iro iro = (InterfaceC0618Kmj) objA00;
            Long l = (Long) r13.element;
            if (l != null) {
                c2470Lce = new C2470Lce(this.$tapMs, l.longValue(), C5326MmW.A00((C5326MmW) 19I.A0F(this.this$0.A04)).currentMonotonicTimestamp());
            } else {
                c2470Lce = null;
            }
            if (iro instanceof Iro) {
                note = iro.A00;
                if (this.$isHostedInChatHeads) {
                    3lM.A01(this.$c, (UAF) null, String.valueOf(note.A05), String.valueOf(note.A06));
                    unit = Unit.INSTANCE;
                } else {
                    fragmentActivity = this.$fragmentActivity;
                    if (fragmentActivity == null) {
                        unit = Unit.INSTANCE;
                    } else {
                        2Sn r6 = (2Sn) 19I.A0F(this.this$0.A08);
                        UserKey userKeyA0U = 4HW.A0U(String.valueOf(note.A06));
                        2Sp r3 = r6.A00(this.$c, this.this$0.A02, userKeyA0U);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = c2470Lce;
                        this.L$4 = note;
                        this.L$5 = fragmentActivity;
                        this.J$0 = jLongValue;
                        this.label = 2;
                        objA00 = 4li.A00(r3.A00(), this);
                        if (objA00 == r1) {
                            return r1;
                        }
                        User user2 = (User) objA00;
                        if (fragmentActivity.isFinishing()) {
                        }
                        unit = Unit.INSTANCE;
                    }
                }
            } else if (csz.areEqual(iro, KME.A00)) {
                unit = Unit.INSTANCE;
            } else if (csz.areEqual(iro, KMF.A00)) {
                if (c2470Lce != null) {
                    ((C5326MmW) 19I.A0F(this.this$0.A04)).A0A(c2470Lce, 18j.A00(2102));
                }
                Ay6.A00(this.$c, this.this$0, 2132038480);
                unit = Unit.INSTANCE;
            } else {
                if (!csz.areEqual(iro, KMD.A00)) {
                    throw 18k.A1A();
                }
                if (c2470Lce != null) {
                    ((C5326MmW) 19I.A0F(this.this$0.A04)).A0A(c2470Lce, 18j.A00(2101));
                }
                Ay6.A00(this.$c, this.this$0, 2132038481);
                unit = Unit.INSTANCE;
            }
            this.this$0.A0C.set(false);
            return unit;
        } catch (Throwable th) {
            this.this$0.A0C.set(false);
            throw th;
        }
    }
}
