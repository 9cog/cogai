.class public final synthetic Lgum;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lguo;

.field public final synthetic b:Lgsf;


# direct methods
.method public synthetic constructor <init>(Lguo;Lgsf;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgum;->a:Lguo;

    .line 5
    .line 6
    iput-object p2, p0, Lgum;->b:Lgsf;

    .line 7
    .line 8
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object p1, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "onItemTrashCanClick"

    .line 8
    .line 9
    const/16 v1, 0x167

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 12
    .line 13
    const-string v3, "LiveCaptionLanguagePortalActivity.java"

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    iget-object v0, p0, Lgum;->b:Lgsf;

    .line 22
    .line 23
    iget-object v1, v0, Lgsf;->a:Ljava/lang/String;

    .line 24
    .line 25
    const-string v4, "onItemTrashCanClick %s"

    .line 26
    .line 27
    invoke-interface {p1, v4, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Lgvo;->g(Lgsf;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    sget-object p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 37
    .line 38
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Llpe;

    .line 43
    .line 44
    const-string p1, "showRemoveLanguagePropertyDialog"

    .line 45
    .line 46
    const/16 v1, 0x1b9

    .line 47
    .line 48
    invoke-interface {p0, v2, p1, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    iget-object p1, v0, Lgsf;->a:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, "showRemoveLanguagePropertyDialog: %s shouldn\'t be removed"

    .line 57
    .line 58
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    iget-object p0, p0, Lgum;->a:Lguo;

    .line 63
    .line 64
    iget-object p0, p0, Lguo;->y:Lgup;

    .line 65
    .line 66
    iget-object p0, p0, Lgup;->d:Lgtt;

    .line 67
    .line 68
    move-object p1, p0

    .line 69
    check-cast p1, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-static {v0, p1}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v0, Lguh;

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    invoke-direct {v0, p0, v1}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    const v1, 0x7f130258

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1, v0}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lgug;

    .line 92
    .line 93
    const/4 v1, 0x2

    .line 94
    invoke-direct {v0, v1}, Lgug;-><init>(I)V

    .line 95
    .line 96
    .line 97
    const v1, 0x7f13024b

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v1, v0}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 101
    .line 102
    .line 103
    check-cast p0, Lah;

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Lgsn;->aB(Lah;)V

    .line 106
    .line 107
    .line 108
    return-void
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
