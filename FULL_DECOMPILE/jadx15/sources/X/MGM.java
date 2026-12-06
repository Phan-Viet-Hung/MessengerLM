package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v23 X.MGM[], still in use, count: 1, list:
  (r0v23 X.MGM[]) from 0x016a: INVOKE (r0v23 X.MGM[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MGM {
    CitationReference("citation_reference"),
    CitationSource("citation_source"),
    CitationTye("citation_type"),
    CanonicalDestination("canonical_destination"),
    CanonicalEntrypoint("canonical_entrypoint"),
    CanonicalSurface("canonical_surface"),
    /* JADX INFO: Fake field, exist only in values array */
    Debug("debug"),
    DestinationSessionId("destination_session_id"),
    /* JADX INFO: Fake field, exist only in values array */
    Entrypoint("entrypoint"),
    ErrorMessage("error_message"),
    IsPrimaryResponse("is_primary_response"),
    /* JADX INFO: Fake field, exist only in values array */
    MustacheTextContent("mustache_text_content"),
    PromptSessionId("prompt_session_id"),
    ResponseId("response_id"),
    SelectedItem("selected_item"),
    /* JADX INFO: Fake field, exist only in values array */
    Surface("surface"),
    SurveyId("survey_id"),
    Target("target"),
    TestArmName("test_arm_name"),
    ThreadId("thread_id"),
    ThreadSessionId("thread_session_id"),
    ViewName("view_name");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(mgmArr);
    }

    public MGM(String str) {
        super(str, i);
        this.value = str;
    }

    public static MGM valueOf(String str) {
        return (MGM) Enum.valueOf(MGM.class, str);
    }

    public static MGM[] values() {
        return (MGM[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
