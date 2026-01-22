.class final Limb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {}, Limd;->j()Limc;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    iput-object p0, v6, Limc;->a:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, v6, Limc;->b:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v6, v1}, Limc;->d(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v6, v2}, Limc;->c(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v6, v3}, Limc;->f(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v4}, Limc;->b(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, v5}, Limc;->g(I)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    const/4 v0, 0x0

    .line 63
    :goto_0
    if-ge v0, p0, :cond_2

    .line 64
    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v1}, Liln;->f(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, v6, Limc;->c:Llgl;

    .line 75
    .line 76
    if-nez v2, :cond_1

    .line 77
    .line 78
    iget-object v2, v6, Limc;->d:Llgq;

    .line 79
    .line 80
    if-nez v2, :cond_0

    .line 81
    .line 82
    sget v2, Llgq;->d:I

    .line 83
    .line 84
    new-instance v2, Llgl;

    .line 85
    .line 86
    invoke-direct {v2}, Llgl;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v2, v6, Limc;->c:Llgl;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_0
    sget v2, Llgq;->d:I

    .line 93
    .line 94
    new-instance v2, Llgl;

    .line 95
    .line 96
    invoke-direct {v2}, Llgl;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v2, v6, Limc;->c:Llgl;

    .line 100
    .line 101
    iget-object v2, v6, Limc;->c:Llgl;

    .line 102
    .line 103
    iget-object v3, v6, Limc;->d:Llgq;

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 106
    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    iput-object v2, v6, Limc;->d:Llgq;

    .line 110
    .line 111
    :cond_1
    :goto_1
    iget-object v2, v6, Limc;->c:Llgl;

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Llgl;->h(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    add-int/lit8 v0, v0, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    invoke-virtual {v6}, Limc;->a()Limd;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0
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

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Limd;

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
