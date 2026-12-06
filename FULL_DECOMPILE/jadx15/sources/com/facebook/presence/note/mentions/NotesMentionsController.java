package com.facebook.presence.note.mentions;

import X.001;
import X.02y;
import X.04M;
import X.0MK;
import X.0SF;
import X.18k;
import X.190;
import X.1BG;
import X.1DJ;
import X.1EX;
import X.1G9;
import X.1HI;
import X.1Jx;
import X.1PS;
import X.1Pz;
import X.1QV;
import X.1fA;
import X.4li;
import X.5Bx;
import X.5Jf;
import X.7Bs;
import X.APp;
import X.AbstractC1602L6v;
import X.C5412MpT;
import X.Cqi;
import X.Dhh;
import X.Hsi;
import X.NGW;
import X.Omg;
import X.Q0A;
import X.QJX;
import X.csz;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesMentionsController {
    public 02y A00;
    public final FbUserSession A01;
    public final 0MK A02;
    public final List A03;

    public NotesMentionsController(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        1DJ.A01(fbUserSession, 131125);
        this.A02 = 1DJ.A01(fbUserSession, 148267);
        this.A03 = 001.A0z();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x010d -> B:47:0x0113). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object A00(android.content.Context r11, com.facebook.presence.note.mentions.NotesMentionsController r12, com.facebook.presence.note.settings.model.NotesAudienceControlType r13, java.util.List r14, X.5Bx r15) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.note.mentions.NotesMentionsController.A00(android.content.Context, com.facebook.presence.note.mentions.NotesMentionsController, com.facebook.presence.note.settings.model.NotesAudienceControlType, java.util.List, X.5Bx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static final Object A01(Context context, NotesMentionsController notesMentionsController, 5Bx r11, long j) {
        NGW ngw;
        if (r11 instanceof NGW) {
            ngw = (NGW) r11;
            if (ngw.$t == 3) {
                int i = ngw.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngw.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngw = new NGW(notesMentionsController, r11, 3);
                }
            } else {
                ngw = new NGW(notesMentionsController, r11, 3);
            }
        } else {
            ngw = new NGW(notesMentionsController, r11, 3);
        }
        Object objA00 = ngw.A06;
        1HI r7 = 1HI.A02;
        int i2 = ngw.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                190.A03(98848);
                FbUserSession fbUserSession = notesMentionsController.A01;
                if (!1fA.A00(fbUserSession)) {
                    190.A03(100286);
                    Hsi hsi = new Hsi(context);
                    1BG r2 = new 1BG();
                    r2.A03(String.valueOf(j));
                    SettableFuture settableFutureA04 = hsi.A04(fbUserSession, new User(r2), false);
                    ngw.A02 = null;
                    ngw.A03 = null;
                    ngw.A04 = null;
                    ngw.A05 = null;
                    ngw.A01 = j;
                    ngw.A00 = 1;
                    objA00 = 4li.A00(settableFutureA04, ngw);
                    if (objA00 == r7) {
                        return r7;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
            ThreadKey threadKey = (ThreadKey) objA00;
            if (threadKey == null || !ThreadKey.A0r(threadKey)) {
                return null;
            }
            return threadKey;
        } catch (Exception unused) {
        }
    }

    public final void A02() {
        this.A00 = null;
        5Jf r0 = ((Omg) this.A02.DRE()).A03;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
    }

    public final void A03(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, String str, Function1 function1, int i) {
        02y r0 = this.A00;
        if (r0 != null && AbstractC1602L6v.A0E(r0) == i) {
            02y r1 = this.A00;
            if (str.equals(r1 != null ? r1.second : null)) {
                return;
            }
        }
        this.A00 = 02y.A00(Integer.valueOf(i), str);
        Omg omg = (Omg) this.A02.DRE();
        String strA0e = QJX.A0e("@", str);
        Dhh.A1Q(omg.A03);
        omg.A03 = 1G9.A04(1EX.A00(), new Q0A(context, omg, strA0e, (5Bx) null, function1), lifecycleCoroutineScope);
    }

    public final void A04(1PS r9, 1Pz r10, Integer num, String str, String str2, String str3, Function0 function0, Function1 function1) {
        csz.A0q(r9, 0);
        7Bs.A17(1, r10, str, str2);
        02y r0 = this.A00;
        if (r0 != null) {
            int iA0E = AbstractC1602L6v.A0E(r0);
            String str4 = (String) r0.second;
            if (num != null && function0 != null && str3 != null) {
                String strA0b = 0SF.A0b(str2.substring(1), " ");
                int length = str4.length() - 1;
                if ((C5412MpT.A00(str3) - length) + strA0b.length() > num.intValue()) {
                    function0.invoke();
                    A02();
                    return;
                }
            }
            int i = iA0E + 1;
            int length2 = (str4.length() + i) - 1;
            MentionData mentionData = new MentionData(str, str2, iA0E);
            List list = this.A03;
            list.add(mentionData);
            function1.invoke(list);
            String strA0b2 = 0SF.A0b(str2.substring(1), " ");
            1QV eventTrigger = 1Jx.getEventTrigger(r9, -122250828, r10);
            if (eventTrigger != null) {
                Cqi cqi = new Cqi();
                cqi.A02 = strA0b2;
                cqi.A01 = i;
                cqi.A00 = length2;
                cqi.A03 = true;
                eventTrigger.A00(cqi, new Object[0]);
            }
            int length3 = i + strA0b2.length();
            APp.A0A(r9, r10, 0, 0);
            APp.A0A(r9, r10, length3, length3);
        }
    }
}
