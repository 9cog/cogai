.class public Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;
.super Ldaw;
.source "PG"


# static fields
.field private static final v:Llph;


# instance fields
.field public q:Lacg;

.field public r:Lcnt;

.field public s:Ldbv;

.field public t:Ldbk;

.field public u:Ldax;

.field private w:Landroid/widget/Spinner;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->v:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ldaw;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 2
    .line 3
    iget-object v0, v0, Ldbv;->d:Labl;

    .line 4
    .line 5
    invoke-virtual {v0}, Labk;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llgy;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 12
    .line 13
    iget-object v1, v1, Ldbv;->b:Labl;

    .line 14
    .line 15
    invoke-virtual {v1}, Labk;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Locale;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 22
    .line 23
    iget-object v2, v2, Ldbv;->c:Labl;

    .line 24
    .line 25
    invoke-virtual {v2}, Labk;->a()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Llhz;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->t:Ldbk;

    .line 38
    .line 39
    new-instance v3, Ldbh;

    .line 40
    .line 41
    invoke-direct {v3}, Ldbh;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-static {v3}, Lj$/util/Comparator$-CC;->comparing(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3, v2}, Llgq;->C(Ljava/util/Comparator;Ljava/lang/Iterable;)Llgq;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iput-object v2, v0, Ldbk;->a:Llgq;

    .line 53
    .line 54
    invoke-virtual {v0}, Ldbk;->clear()V

    .line 55
    .line 56
    .line 57
    iget-object v2, v0, Ldbk;->a:Llgq;

    .line 58
    .line 59
    invoke-static {v2}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    new-instance v3, Ldbh;

    .line 64
    .line 65
    invoke-direct {v3}, Ldbh;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2, v3}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v3, Ldbi;

    .line 73
    .line 74
    invoke-direct {v3}, Ldbi;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-interface {v2, v3}, Lj$/util/stream/Stream;->toArray(Ljava/util/function/IntFunction;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, [Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ldbk;->addAll([Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ldbk;->notifyDataSetChanged()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->t:Ldbk;

    .line 90
    .line 91
    iget-object v0, v0, Ldbk;->a:Llgq;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Llgq;->indexOf(Ljava/lang/Object;)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->w:Landroid/widget/Spinner;

    .line 98
    .line 99
    invoke-virtual {v2, v0}, Landroid/widget/Spinner;->setSelection(I)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 103
    .line 104
    iget-object v2, v0, Ldbv;->m:Ljava/util/Locale;

    .line 105
    .line 106
    if-nez v2, :cond_0

    .line 107
    .line 108
    iput-object v1, v0, Ldbv;->m:Ljava/util/Locale;

    .line 109
    .line 110
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->u:Ldax;

    .line 111
    .line 112
    invoke-virtual {p0}, Ldax;->v()V

    .line 113
    .line 114
    .line 115
    :cond_1
    return-void
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Ldaw;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->v:Llph;

    .line 5
    .line 6
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Llpe;

    .line 11
    .line 12
    const-string v0, "onCreate"

    .line 13
    .line 14
    const/16 v1, 0x54

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity"

    .line 17
    .line 18
    const-string v3, "TtsVoicesSelectionActivity.java"

    .line 19
    .line 20
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Llpe;

    .line 25
    .line 26
    const-string v0, "TtsVoicesSelectionActivity::onCreate"

    .line 27
    .line 28
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f140585

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->setTheme(I)V

    .line 35
    .line 36
    .line 37
    const p1, 0x7f0d0026

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lacj;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->q:Lacg;

    .line 46
    .line 47
    invoke-direct {p1, p0, v0}, Lacj;-><init>(Lack;Lacg;)V

    .line 48
    .line 49
    .line 50
    const-class v0, Ldbv;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ldbv;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 59
    .line 60
    iget-object p1, p1, Ldbv;->c:Labl;

    .line 61
    .line 62
    new-instance v0, Ldbf;

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-direct {v0, p0, v1}, Ldbf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 72
    .line 73
    iget-object p1, p1, Ldbv;->b:Labl;

    .line 74
    .line 75
    new-instance v0, Ldbf;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-direct {v0, p0, v1}, Ldbf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 85
    .line 86
    iget-object p1, p1, Ldbv;->d:Labl;

    .line 87
    .line 88
    new-instance v0, Ldbf;

    .line 89
    .line 90
    const/4 v2, 0x2

    .line 91
    invoke-direct {v0, p0, v2}, Ldbf;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p0, v0}, Labk;->d(Labc;Labm;)V

    .line 95
    .line 96
    .line 97
    new-instance p1, Ldax;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->s:Ldbv;

    .line 100
    .line 101
    iget-object v2, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->r:Lcnt;

    .line 102
    .line 103
    invoke-direct {p1, p0, v0, v2}, Ldax;-><init>(Landroid/content/Context;Ldbv;Lcnt;)V

    .line 104
    .line 105
    .line 106
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->u:Ldax;

    .line 107
    .line 108
    const p1, 0x7f0a03c3

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Landroid/support/v7/widget/RecyclerView;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->u:Ldax;

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/support/v7/widget/RecyclerView;->U(Lkp;)V

    .line 120
    .line 121
    .line 122
    new-instance v0, Liz;

    .line 123
    .line 124
    invoke-direct {v0, p0}, Liz;-><init>(Landroid/content/Context;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Landroid/support/v7/widget/RecyclerView;->as(Lkr;)V

    .line 128
    .line 129
    .line 130
    new-instance p1, Ldbk;

    .line 131
    .line 132
    invoke-direct {p1, p0}, Ldbk;-><init>(Landroid/content/Context;)V

    .line 133
    .line 134
    .line 135
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->t:Ldbk;

    .line 136
    .line 137
    const p1, 0x7f0a03aa

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Landroid/widget/Spinner;

    .line 145
    .line 146
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->w:Landroid/widget/Spinner;

    .line 147
    .line 148
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->t:Ldbk;

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->w:Landroid/widget/Spinner;

    .line 154
    .line 155
    new-instance v0, Ldbg;

    .line 156
    .line 157
    invoke-direct {v0, p0}, Ldbg;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 161
    .line 162
    .line 163
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->w:Landroid/widget/Spinner;

    .line 164
    .line 165
    invoke-virtual {p0, v1}, Landroid/widget/Spinner;->setLongClickable(Z)V

    .line 166
    .line 167
    .line 168
    return-void
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method protected final onStart()V
    .locals 1

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ldaw;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method protected final onStop()V
    .locals 1

    .line 1
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ldaw;->onStop()V

    .line 7
    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
