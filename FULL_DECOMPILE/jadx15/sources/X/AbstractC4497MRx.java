package X;

import android.content.Context;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MRx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4497MRx {
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[PHI: r18
      0x00fd: PHI (r18v4 int) = (r18v1 int), (r18v5 int) binds: [B:60:0x0199, B:47:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x019d A[PHI: r18
      0x019d: PHI (r18v2 int) = (r18v1 int), (r18v5 int) binds: [B:60:0x0199, B:47:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    public static void A00(Context context, FbUserSession fbUserSession, Note note, C2486Lcu c2486Lcu, String str, String str2, boolean z, boolean z2) {
        JSONObject jSONObject;
        long jA12;
        long jA13;
        boolean z3;
        long jOptLong;
        ThreadParticipant threadParticipantA00;
        ParticipantInfo participantInfo;
        String str3;
        Long l;
        190.A03(100205);
        NotesReactionsManager notesReactionsManager = new NotesReactionsManager(fbUserSession, context);
        if (str2 != null) {
            if (!z) {
                ThreadKey threadKey = c2486Lcu.A04;
                if (threadKey != null) {
                    190.A03(98787);
                    HOp hOpA00 = HOp.A00(fbUserSession, threadKey, c2486Lcu.A05, new C5986Myn(context, note, null, c2486Lcu, null, null, 0Rv.A00, "notes_consumption", true, z2), ImmutableList.of(new 4te(fbUserSession, context)));
                    String strA0w = 4HW.A0w();
                    AlO alO = new AlO();
                    ((6Eb) alO).A08 = "";
                    alO.A02 = str;
                    ((6Eb) alO).A0A = strA0w;
                    hOpA00.FdH(fbUserSession, (5zX) null, new 5qS(alO), "unknown", (String) null);
                    return;
                }
                return;
            }
            notesReactionsManager.A04(str, str2, (String) null, (String) null);
            4ax r7 = (4ax) 1DJ.A06(fbUserSession, 131103);
            r7.A0O((MsgrNoteEntryPoint) null, 14);
            5U7 r3 = (5U7) 1DJ.A06(fbUserSession, 98919);
            ThreadKey threadKey2 = c2486Lcu.A04;
            if (threadKey2 != null) {
                2bL r12 = c2486Lcu.A0B ? 2bL.A05 : 2bL.A0O;
                NavigationTrigger navigationTrigger = c2486Lcu.A05;
                ThreadSummary threadSummary = (ThreadSummary) c2486Lcu.A09.getValue();
                8eU r0 = c2486Lcu.A02;
                Long lValueOf = Long.valueOf(note.A05);
                long j = note.A07;
                int iOptInt = c2486Lcu.A00;
                boolean z4 = c2486Lcu.A0A;
                4bA r25 = r7.A0D(c2486Lcu.A06, false);
                UAF uaf = c2486Lcu.A03;
                Integer num = c2486Lcu.A08;
                csz.A0i(r0);
                AtomicBoolean atomicBoolean = r3.A09;
                Long lValueOf2 = null;
                String str4 = navigationTrigger != null ? navigationTrigger.A07 : null;
                2lG r21 = 2lG.A1b;
                if (str4 != null) {
                    try {
                        jSONObject = new JSONObject(str4);
                    } catch (JSONException e) {
                        AbstractC1603L6w.A1H(AbstractC1602L6v.A0W(r3.A05), "note_conversion_extra_data_parse_failed", 4HV.A00(105), e);
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
                if (!18m.A1Y(5U7.A0E, 14)) {
                    if (jSONObject == null) {
                        lValueOf2 = lValueOf;
                    } else if (jSONObject.optLong("note_id", -1L) != -1) {
                        lValueOf2 = Long.valueOf(jSONObject.optLong("note_id", -1L));
                    }
                }
                if (!((1WW) 19I.A0F(r3.A07)).A0G()) {
                    r25 = 4bA.A02;
                } else if (jSONObject != null) {
                    String strOptString = jSONObject.optString(18j.A00(121));
                    if ("active_now".equals(strOptString)) {
                        r25 = 4bA.A01;
                    } else {
                        r25 = 18j.A00(209).equals(strOptString) ? 4bA.A04 : 4bA.A03;
                    }
                }
                if (threadSummary == null || (l = threadSummary.A1S) == null) {
                    jA12 = threadKey2.A19() ? threadKey2.A01 : threadKey2.A12();
                } else {
                    jA12 = l.longValue();
                }
                if (threadKey2.A19()) {
                    jA13 = (threadSummary == null || (threadParticipantA00 = 5U7.A00(r3, threadSummary)) == null || (participantInfo = threadParticipantA00.A05) == null || (str3 = participantInfo.A0F.id) == null) ? -1L : Long.parseLong(str3);
                } else {
                    jA13 = threadKey2.A12();
                }
                if (jSONObject != null) {
                    iOptInt = jSONObject.optInt("rp", -1);
                    if (jSONObject.optLong("story_id", -1L) != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else if (z4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (jSONObject == null) {
                    jOptLong = j;
                } else {
                    jOptLong = jSONObject.optLong("note_music_id", -1L) != -1 ? jSONObject.optLong("note_music_id", -1L) : 0L;
                    2bL r43 = r12;
                    4bA r44 = r25;
                    2lF.A04(r21, r43, r44, 2bQ.A07, r3.A03, (2lF) 19I.A0F(r3.A06), lValueOf2, jSONObject.optString("r"), jSONObject.optString("rfv"), 5U7.A01(jSONObject), jSONObject.optDouble("rs", 0.0d), iOptInt, jA12, jA13, z3, false, 001.A1W(r0, 8eU.A0G));
                }
                if (!z2) {
                    ((4ax) 1DJ.A06(r3.A03, 131103)).A0I(r21, r0, 2bM.A0A, uaf, r25, 2bQ.A0S, (C2407LbU) null, (Boolean) null, num, lValueOf2, Long.valueOf(jA13), (String) null, iOptInt, jA13, jOptLong, jA12, 001.A1W(r12, 2bL.A05), z3);
                }
                5U7.A02(r3, threadKey2, threadSummary, navigationTrigger, ImmutableList.of(), (String) null, atomicBoolean, r3.A0C, 14, 0);
            }
        }
    }
}
