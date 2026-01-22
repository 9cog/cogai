.class public final Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public debugInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

.field public entities:Ljava/util/List;

.field public extrasInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

.field public id:Ljava/lang/String;

.field public opaquePayload:Ljava/lang/String;

.field public stats:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

.field public success:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfrk;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Lfrk;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->CREATOR:Landroid/os/Parcelable$Creator;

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

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public static create()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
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

.method private readFromParcel(Landroid/os/Parcel;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->id:Ljava/lang/String;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->id:Ljava/lang/String;

    .line 16
    .line 17
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v0, v3, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v3, v2

    .line 27
    :goto_1
    iput-boolean v3, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->success:Z

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->entities:Ljava/util/List;

    .line 36
    .line 37
    goto :goto_4

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    new-array v3, v0, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entity;

    .line 43
    .line 44
    :goto_2
    if-ge v2, v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    move-object v4, v1

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    sget-object v4, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 55
    .line 56
    invoke-interface {v4, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entity;

    .line 61
    .line 62
    :goto_3
    aput-object v4, v3, v2

    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->entities:Ljava/util/List;

    .line 72
    .line 73
    :goto_4
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->stats:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_5
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 83
    .line 84
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

    .line 89
    .line 90
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->stats:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

    .line 91
    .line 92
    :goto_5
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_6

    .line 97
    .line 98
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->debugInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_6
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 102
    .line 103
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

    .line 108
    .line 109
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->debugInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

    .line 110
    .line 111
    :goto_6
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_7

    .line 116
    .line 117
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->extrasInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_7
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 121
    .line 122
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->extrasInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

    .line 129
    .line 130
    :goto_7
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_8

    .line 135
    .line 136
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->opaquePayload:Ljava/lang/String;

    .line 137
    .line 138
    return-void

    .line 139
    :cond_8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->opaquePayload:Ljava/lang/String;

    .line 144
    .line 145
    return-void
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


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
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

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->id:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->id:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-boolean v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->success:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 28
    .line 29
    .line 30
    :goto_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->entities:Ljava/util/List;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 35
    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_2
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->entities:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->entities:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entity;

    .line 67
    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entity;->writeToParcel(Landroid/os/Parcel;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_3
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->stats:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

    .line 82
    .line 83
    if-nez v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 86
    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_5
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->stats:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;

    .line 93
    .line 94
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Stats;->writeToParcel(Landroid/os/Parcel;I)V

    .line 95
    .line 96
    .line 97
    :goto_4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->debugInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

    .line 98
    .line 99
    if-nez v0, :cond_6

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 102
    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->debugInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;

    .line 109
    .line 110
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$DebugInfo;->writeToParcel(Landroid/os/Parcel;I)V

    .line 111
    .line 112
    .line 113
    :goto_5
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->extrasInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

    .line 114
    .line 115
    if-nez v0, :cond_7

    .line 116
    .line 117
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 118
    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_7
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->extrasInfo:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;

    .line 125
    .line 126
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$ExtrasInfo;->writeToParcel(Landroid/os/Parcel;I)V

    .line 127
    .line 128
    .line 129
    :goto_6
    iget-object p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->opaquePayload:Ljava/lang/String;

    .line 130
    .line 131
    if-nez p2, :cond_8

    .line 132
    .line 133
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_8
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 138
    .line 139
    .line 140
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$Entities;->opaquePayload:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    return-void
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
