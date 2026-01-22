.class public final Lcpt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcpe;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Landroid/content/Context;

.field private final c:Lftc;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcpt;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lftc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcpt;->b:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcpt;->c:Lftc;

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

.method private final b(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcpt;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    sget-object v0, Lcpv;->a:Lcps;

    .line 2
    .line 3
    const v0, 0x7f1300b5

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcpt;->c:Lftc;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x6

    .line 14
    invoke-virtual {v1, v3, v0, v2}, Lftc;->B(ILjava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    const v0, 0x7f1300cd

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcpt;->c:Lftc;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v1, v3, v0, v2}, Lftc;->B(ILjava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    const v0, 0x7f1300ca

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Lcpv;->b:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v2, p0, Lcpt;->c:Lftc;

    .line 40
    .line 41
    invoke-virtual {v2, v3, v0, v1}, Lftc;->D(ILjava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f13009e

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcpv;->d:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v2, p0, Lcpt;->c:Lftc;

    .line 54
    .line 55
    invoke-virtual {v2, v3, v0, v1}, Lftc;->D(ILjava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const v0, 0x7f13009c

    .line 59
    .line 60
    .line 61
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p0, Lcpt;->c:Lftc;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    invoke-virtual {v1, v3, v0, v2}, Lftc;->D(ILjava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const v0, 0x7f13009d

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, v0}, Lcpt;->b(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object p0, p0, Lcpt;->c:Lftc;

    .line 79
    .line 80
    const-wide/16 v1, 0x0

    .line 81
    .line 82
    invoke-virtual {p0, v3, v0, v1, v2}, Lftc;->C(ILjava/lang/String;J)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lcpt;->a:Llph;

    .line 86
    .line 87
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Llpe;

    .line 92
    .line 93
    const-string v0, "clearPrefs"

    .line 94
    .line 95
    const/16 v1, 0x46

    .line 96
    .line 97
    const-string v2, "com/google/android/apps/miphone/aiai/captions/prefs/multiprocess/callimpl/CaptionsMultiProcessPreferencesResetterImpl"

    .line 98
    .line 99
    const-string v3, "CaptionsMultiProcessPreferencesResetterImpl.java"

    .line 100
    .line 101
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Llpe;

    .line 106
    .line 107
    const-string v0, "CaptionsMultiProcessPreferencesResetterImpl::clearPrefs(), completed"

    .line 108
    .line 109
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-void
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
