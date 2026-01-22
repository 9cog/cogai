.class final Ldql;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Ldqm;

.field final synthetic b:Lj$/time/Instant;

.field final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public constructor <init>(Ldqm;Ljava/lang/Class;Lj$/time/Instant;Loei;I)V
    .locals 0

    .line 1
    iput p5, p0, Ldql;->d:I

    iput-object p1, p0, Ldql;->a:Ldqm;

    iput-object p2, p0, Ldql;->c:Ljava/lang/Object;

    iput-object p3, p0, Ldql;->b:Lj$/time/Instant;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Ldqm;Ljava/lang/String;Lj$/time/Instant;Loei;I)V
    .locals 0

    .line 2
    iput p5, p0, Ldql;->d:I

    iput-object p1, p0, Ldql;->a:Ldqm;

    iput-object p2, p0, Ldql;->c:Ljava/lang/Object;

    iput-object p3, p0, Ldql;->b:Lj$/time/Instant;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Ldql;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Ldql;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ldql;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Ldql;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Ldql;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Ldql;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Ldql;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v0, p0, Ldql;->a:Ldqm;

    .line 11
    .line 12
    iget-object v0, v0, Ldqm;->d:Ljfj;

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Class;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ljfj;->c(Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    sget-object p1, Ldqm;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, Ldql;->b:Lj$/time/Instant;

    .line 26
    .line 27
    iget-object p0, p0, Ldql;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Ldqm;->b:Ljava/lang/String;

    .line 30
    .line 31
    check-cast p0, Ljava/lang/Class;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v2, "[%s] Completed removeAllByLabelTypeAsync [labelClass: %s] [requestTimestamp: %s]"

    .line 38
    .line 39
    invoke-interface {p1, v2, v1, p0, v0}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Locn;->a:Locn;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Ldql;->a:Ldqm;

    .line 49
    .line 50
    iget-object v0, p1, Ldqm;->f:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Ljava/lang/Class;

    .line 67
    .line 68
    iget-object v2, p1, Ldqm;->d:Ljfj;

    .line 69
    .line 70
    invoke-interface {v2, v1}, Ljfj;->c(Ljava/lang/Class;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    sget-object p1, Ldqm;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object v0, p0, Ldql;->c:Ljava/lang/Object;

    .line 81
    .line 82
    iget-object p0, p0, Ldql;->b:Lj$/time/Instant;

    .line 83
    .line 84
    const-string v1, "[%s] Completed removeAllByPackageAsync [packageName: %s] [requestTimestamp: %s]"

    .line 85
    .line 86
    sget-object v2, Ldqm;->b:Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {p1, v1, v2, v0, p0}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Locn;->a:Locn;

    .line 92
    .line 93
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 12

    .line 1
    iget p1, p0, Ldql;->d:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Ldql;

    .line 6
    .line 7
    iget-object v1, p0, Ldql;->a:Ldqm;

    .line 8
    .line 9
    iget-object v0, p0, Ldql;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v3, p0, Ldql;->b:Lj$/time/Instant;

    .line 12
    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, Ljava/lang/Class;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v0, p1

    .line 18
    move-object v4, p2

    .line 19
    invoke-direct/range {v0 .. v5}, Ldql;-><init>(Ldqm;Ljava/lang/Class;Lj$/time/Instant;Loei;I)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance p1, Ldql;

    .line 24
    .line 25
    iget-object v7, p0, Ldql;->a:Ldqm;

    .line 26
    .line 27
    iget-object v0, p0, Ldql;->c:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v9, p0, Ldql;->b:Lj$/time/Instant;

    .line 30
    .line 31
    move-object v8, v0

    .line 32
    check-cast v8, Ljava/lang/String;

    .line 33
    .line 34
    const/4 v11, 0x0

    .line 35
    move-object v6, p1

    .line 36
    move-object v10, p2

    .line 37
    invoke-direct/range {v6 .. v11}, Ldql;-><init>(Ldqm;Ljava/lang/String;Lj$/time/Instant;Loei;I)V

    .line 38
    .line 39
    .line 40
    return-object p1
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
