package com.facebook.presence.status.creation.mentions;

import X.04M;
import X.18k;
import X.190;
import X.19I;
import X.1BG;
import X.1HI;
import X.1fA;
import X.4li;
import X.5Bx;
import X.Hsi;
import X.NGW;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusMentionMessageSender {
    public FbUserSession A00;
    public 19I A01;

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x010c -> B:47:0x0112). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object A00(android.content.Context r11, com.facebook.presence.note.settings.model.NotesAudienceControlType r12, com.facebook.presence.status.creation.mentions.StatusMentionMessageSender r13, java.util.List r14, X.5Bx r15) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.creation.mentions.StatusMentionMessageSender.A00(android.content.Context, com.facebook.presence.note.settings.model.NotesAudienceControlType, com.facebook.presence.status.creation.mentions.StatusMentionMessageSender, java.util.List, X.5Bx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static final Object A01(Context context, StatusMentionMessageSender statusMentionMessageSender, 5Bx r11, long j) {
        NGW ngw;
        if (r11 instanceof NGW) {
            ngw = (NGW) r11;
            if (ngw.$t == 4) {
                int i = ngw.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngw.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngw = new NGW(statusMentionMessageSender, r11, 4);
                }
            } else {
                ngw = new NGW(statusMentionMessageSender, r11, 4);
            }
        } else {
            ngw = new NGW(statusMentionMessageSender, r11, 4);
        }
        Object objA00 = ngw.A06;
        1HI r7 = 1HI.A02;
        int i2 = ngw.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                190.A03(98848);
                FbUserSession fbUserSession = statusMentionMessageSender.A00;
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
}
