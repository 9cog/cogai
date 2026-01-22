.class public final synthetic Liev;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Liev;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Liev;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Liev;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Llww;

    .line 6
    .line 7
    iget-object p0, p0, Liev;->a:Ljava/lang/Object;

    .line 8
    .line 9
    new-instance v0, Lies;

    .line 10
    .line 11
    check-cast p0, Llwo;

    .line 12
    .line 13
    invoke-direct {v0, p1, p0}, Lies;-><init>(Llww;Llwo;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    check-cast p1, Lhzu;

    .line 18
    .line 19
    iget-object p0, p0, Liev;->a:Ljava/lang/Object;

    .line 20
    .line 21
    sget-object v0, Lhzu;->b:Lhzu;

    .line 22
    .line 23
    if-eq p1, v0, :cond_3

    .line 24
    .line 25
    sget-object v0, Lhzu;->a:Lhzu;

    .line 26
    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object p1, p0

    .line 31
    check-cast p1, Lmns;

    .line 32
    .line 33
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 34
    .line 35
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lmns;->o()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p1, p1, Lmns;->b:Lmnz;

    .line 45
    .line 46
    check-cast p1, Llww;

    .line 47
    .line 48
    sget-object v0, Llww;->a:Llww;

    .line 49
    .line 50
    const/4 v0, 0x5

    .line 51
    invoke-static {v0}, La;->H(I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iput v0, p1, Llww;->c:I

    .line 56
    .line 57
    iget v0, p1, Llww;->b:I

    .line 58
    .line 59
    or-int/lit8 v0, v0, 0x1

    .line 60
    .line 61
    iput v0, p1, Llww;->b:I

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    :goto_0
    move-object p1, p0

    .line 65
    check-cast p1, Lmns;

    .line 66
    .line 67
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 68
    .line 69
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {p1}, Lmns;->o()V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget-object p1, p1, Lmns;->b:Lmnz;

    .line 79
    .line 80
    check-cast p1, Llww;

    .line 81
    .line 82
    sget-object v0, Llww;->a:Llww;

    .line 83
    .line 84
    const/4 v0, 0x4

    .line 85
    invoke-static {v0}, La;->H(I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput v0, p1, Llww;->c:I

    .line 90
    .line 91
    iget v0, p1, Llww;->b:I

    .line 92
    .line 93
    or-int/lit8 v0, v0, 0x1

    .line 94
    .line 95
    iput v0, p1, Llww;->b:I

    .line 96
    .line 97
    :goto_1
    check-cast p0, Lmns;

    .line 98
    .line 99
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Llww;

    .line 104
    .line 105
    return-object p0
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
