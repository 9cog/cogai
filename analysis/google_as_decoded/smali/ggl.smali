.class final Lggl;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lhee;

.field public static final b:Lheb;

.field public static final c:Lheb;

.field public static final d:Lheb;

.field public static final e:Lheb;

.field public static final f:Lheb;

.field public static final g:Lheb;

.field public static final h:Lheb;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0xbb8

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lhee;

    .line 8
    .line 9
    const-string v2, "Sharesheet__app_reported_msg_storage_limit"

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lggl;->a:Lhee;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lheb;

    .line 22
    .line 23
    const-string v2, "Sharesheet__enable_app_reported_incoming_msg_signal"

    .line 24
    .line 25
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, Lggl;->b:Lheb;

    .line 29
    .line 30
    new-instance v1, Lheb;

    .line 31
    .line 32
    const-string v2, "Sharesheet__enable_app_reported_msg_signal"

    .line 33
    .line 34
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Lggl;->c:Lheb;

    .line 38
    .line 39
    new-instance v1, Lheb;

    .line 40
    .line 41
    const-string v2, "Sharesheet__enable_info_logging"

    .line 42
    .line 43
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 44
    .line 45
    .line 46
    sput-object v1, Lggl;->d:Lheb;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Lheb;

    .line 54
    .line 55
    const-string v3, "Sharesheet__enable_locale_on_popular_apps"

    .line 56
    .line 57
    invoke-direct {v2, v3, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 58
    .line 59
    .line 60
    sput-object v2, Lggl;->e:Lheb;

    .line 61
    .line 62
    new-instance v1, Lheb;

    .line 63
    .line 64
    const-string v2, "Sharesheet__enable_nearby_share_exp"

    .line 65
    .line 66
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 67
    .line 68
    .line 69
    sput-object v1, Lggl;->f:Lheb;

    .line 70
    .line 71
    new-instance v1, Lheb;

    .line 72
    .line 73
    const-string v2, "Sharesheet__enable_nearby_share_exp_app_row"

    .line 74
    .line 75
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 76
    .line 77
    .line 78
    sput-object v1, Lggl;->g:Lheb;

    .line 79
    .line 80
    new-instance v1, Lheb;

    .line 81
    .line 82
    const-string v2, "Sharesheet__enable_whatsapp_pecan"

    .line 83
    .line 84
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 85
    .line 86
    .line 87
    sput-object v1, Lggl;->h:Lheb;

    .line 88
    .line 89
    return-void
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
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
.end method
