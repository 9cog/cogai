.class public final Lnfl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnfm;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnfm;

    .line 5
    .line 6
    invoke-direct {v0}, Lnfm;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnfl;->b:Lnfm;

    .line 10
    .line 11
    iput-object p1, p0, Lnfl;->a:Ljin;

    .line 12
    .line 13
    return-void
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lnfl;->b:Lnfm;

    .line 2
    .line 3
    new-instance v1, Lnfm;

    .line 4
    .line 5
    invoke-direct {v1}, Lnfm;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lnfl;->b:Lnfm;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "ViewSemantics"

    .line 2
    .line 3
    return-object p0
    .line 4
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

.method public final c()[Ljava/lang/String;
    .locals 6

    .line 1
    const-string v4, "ViewSemantics__memory_reduction"

    .line 2
    .line 3
    const-string v5, "ViewSemantics__model_version"

    .line 4
    .line 5
    const-string v0, "ViewSemantics__app_blocklist"

    .line 6
    .line 7
    const-string v1, "ViewSemantics__enable_contact_name_from_content_desc"

    .line 8
    .line 9
    const-string v2, "ViewSemantics__enable_debug_heuristic_labeling"

    .line 10
    .line 11
    const-string v3, "ViewSemantics__enable_heuristic_labeling"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
    .line 18
.end method

.method public final bridge synthetic d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lnfl;->b:Lnfm;

    .line 4
    .line 5
    const-string v2, "ViewSemantics__app_blocklist"

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    invoke-interface {v0, v2, v3}, Ljin;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, v1, Lnfm;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, v1, Lnfm;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 18
    .line 19
    iget-object v1, p0, Lnfl;->b:Lnfm;

    .line 20
    .line 21
    const-string v2, "ViewSemantics__enable_contact_name_from_content_desc"

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, v1, Lnfm;->b:Z

    .line 29
    .line 30
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 31
    .line 32
    iget-object v1, p0, Lnfl;->b:Lnfm;

    .line 33
    .line 34
    const-string v2, "ViewSemantics__enable_debug_heuristic_labeling"

    .line 35
    .line 36
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput-boolean v0, v1, Lnfm;->c:Z

    .line 41
    .line 42
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 43
    .line 44
    iget-object v1, p0, Lnfl;->b:Lnfm;

    .line 45
    .line 46
    const-string v2, "ViewSemantics__enable_heuristic_labeling"

    .line 47
    .line 48
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput-boolean v0, v1, Lnfm;->d:Z

    .line 53
    .line 54
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 55
    .line 56
    iget-object v1, p0, Lnfl;->b:Lnfm;

    .line 57
    .line 58
    const-string v2, "ViewSemantics__memory_reduction"

    .line 59
    .line 60
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput-boolean v0, v1, Lnfm;->e:Z

    .line 65
    .line 66
    iget-object v0, p0, Lnfl;->a:Ljin;

    .line 67
    .line 68
    iget-object p0, p0, Lnfl;->b:Lnfm;

    .line 69
    .line 70
    const-wide/16 v1, 0x3e8

    .line 71
    .line 72
    const-string v3, "ViewSemantics__model_version"

    .line 73
    .line 74
    invoke-interface {v0, v3, v1, v2}, Ljin;->d(Ljava/lang/String;J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    iput-wide v0, p0, Lnfm;->f:J

    .line 79
    .line 80
    return-void
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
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
