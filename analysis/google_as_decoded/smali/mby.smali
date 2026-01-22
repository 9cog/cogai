.class public final Lmby;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lizd;Ljava/lang/String;Lj$/time/Duration;)V
    .locals 1

    const-string v0, "dataTypeDescriptor"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "maxAge"

    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmby;->f:Ljava/lang/Object;

    iput-object p2, p0, Lmby;->c:Ljava/lang/Object;

    iput-object p3, p0, Lmby;->b:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lmby;->d:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashSet;

    .line 4
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lmby;->a:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashSet;

    .line 5
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lmby;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lnkv;Ljava/lang/String;Ljava/util/Map;Lobt;Lmpe;Lkzi;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmby;->a:Ljava/lang/Object;

    iput-object p2, p0, Lmby;->b:Ljava/lang/Object;

    iput-object p3, p0, Lmby;->c:Ljava/lang/Object;

    iput-object p4, p0, Lmby;->d:Ljava/lang/Object;

    iput-object p5, p0, Lmby;->f:Ljava/lang/Object;

    iput-object p6, p0, Lmby;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lnlg;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lnlg;->c:Ljava/lang/Object;

    iput-object v0, p0, Lmby;->c:Ljava/lang/Object;

    iget-object v0, p1, Lnlg;->e:Ljava/lang/Object;

    iput-object v0, p0, Lmby;->e:Ljava/lang/Object;

    iget-object v0, p1, Lnlg;->a:Ljava/util/List;

    iput-object v0, p0, Lmby;->d:Ljava/lang/Object;

    iget-object v0, p1, Lnlg;->d:Ljava/lang/Object;

    iput-object v0, p0, Lmby;->a:Ljava/lang/Object;

    iget-object v0, p1, Lnlg;->f:Ljava/lang/Object;

    iput-object v0, p0, Lmby;->b:Ljava/lang/Object;

    iget-object p1, p1, Lnlg;->b:Ljava/lang/Object;

    iput-object p1, p0, Lmby;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/io/OutputStream;)Ljava/util/List;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lmby;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_3

    .line 16
    .line 17
    iget-object v1, p0, Lmby;->a:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v2, p0, Lmby;->b:Ljava/lang/Object;

    .line 20
    .line 21
    sget v3, Ljxg;->a:I

    .line 22
    .line 23
    new-instance v3, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Ljzb;

    .line 43
    .line 44
    move-object v5, v2

    .line 45
    check-cast v5, Landroid/net/Uri;

    .line 46
    .line 47
    invoke-interface {v4, v5}, Ljzb;->b(Landroid/net/Uri;)Ljza;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    new-instance v1, Ljxg;

    .line 64
    .line 65
    invoke-direct {v1, p1, v3}, Ljxg;-><init>(Ljava/io/OutputStream;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/4 v1, 0x0

    .line 70
    :goto_1
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object p0, p0, Lmby;->d:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lhfc;

    .line 92
    .line 93
    invoke-static {v0}, Lhgz;->v(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Ljava/io/OutputStream;

    .line 98
    .line 99
    new-instance v1, Ljava/util/zip/DeflaterOutputStream;

    .line 100
    .line 101
    invoke-direct {v1, p1}, Ljava/util/zip/DeflaterOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-static {v0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    return-object v0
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

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lmby;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Ljah;)V
    .locals 4

    .line 1
    const-string v0, "trigger"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "<this>"

    .line 7
    .line 8
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljbe;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    new-array v2, v2, [Locb;

    .line 15
    .line 16
    new-instance v3, Ljbf;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljah;->name()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v3, p1}, Ljbf;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Locb;

    .line 26
    .line 27
    invoke-direct {p1, v0, v3}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    aput-object p1, v2, v0

    .line 32
    .line 33
    new-instance p1, Ljbf;

    .line 34
    .line 35
    const-string v0, "packageName"

    .line 36
    .line 37
    invoke-direct {p1, v0}, Ljbf;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Locb;

    .line 41
    .line 42
    const-string v3, "field"

    .line 43
    .line 44
    invoke-direct {v0, v3, p1}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    aput-object v0, v2, p1

    .line 49
    .line 50
    invoke-static {v2}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v0, "deletionTrigger"

    .line 55
    .line 56
    invoke-direct {v1, v0, p1}, Ljbe;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lmby;->e:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    return-void
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final d(Ljava/lang/String;Loft;)V
    .locals 2

    .line 1
    sget-object v0, Ljbk;->b:Lhjl;

    .line 2
    .line 3
    iget-object v1, p0, Lmby;->f:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lizd;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Lhjl;->v(Ljava/lang/String;Lizd;)Lizd;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljbk;

    .line 12
    .line 13
    invoke-static {p1}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v1, v0, p1}, Ljbk;-><init>(Lizd;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p2, v1}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljbk;->a()Ljaz;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p0, p0, Lmby;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    return-void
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

.method public final e(Ljbc;)V
    .locals 1

    .line 1
    const-string v0, "medium"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljba;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Ljba;-><init>(Ljbc;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lmby;->d:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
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
