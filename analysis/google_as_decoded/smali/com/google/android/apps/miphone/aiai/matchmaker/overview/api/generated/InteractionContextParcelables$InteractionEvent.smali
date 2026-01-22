.class public final Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public action:I

.field public actionButton:I

.field public actionIndex:I

.field public actionMasked:I

.field public bitmapCropRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

.field public bitmapScaleX:F

.field public bitmapScaleY:F

.field public buttonState:I

.field public deviceId:I

.field public downTimeMs:J

.field public edgeFlags:I

.field public eventTimeMs:J

.field public motionEventFlags:I

.field public orientation:F

.field public rawX:F

.field public rawY:F

.field public source:I

.field public toolMajor:F

.field public toolMinor:F

.field public x:F

.field public xPrecision:F

.field public y:F

.field public yPrecision:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfri;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lfri;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->CREATOR:Landroid/os/Parcelable$Creator;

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

    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public static create()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;-><init>()V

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
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->action:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionButton:I

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionIndex:I

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionMasked:I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->buttonState:I

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->deviceId:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->downTimeMs:J

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->edgeFlags:I

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->motionEventFlags:I

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->orientation:F

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->rawX:F

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->rawY:F

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->source:I

    .line 78
    .line 79
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->toolMajor:F

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->toolMinor:F

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->x:F

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->y:F

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->xPrecision:F

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->yPrecision:F

    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_0

    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapCropRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_0
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 126
    .line 127
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 132
    .line 133
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapCropRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 134
    .line 135
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapScaleX:F

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/os/Parcel;->readFloat()F

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    iput v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapScaleY:F

    .line 146
    .line 147
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 148
    .line 149
    .line 150
    move-result-wide v0

    .line 151
    iput-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->eventTimeMs:J

    .line 152
    .line 153
    return-void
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
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->action:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionButton:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionIndex:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->actionMasked:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->buttonState:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->deviceId:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    iget-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->downTimeMs:J

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->edgeFlags:I

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->motionEventFlags:I

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 44
    .line 45
    .line 46
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->orientation:F

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 49
    .line 50
    .line 51
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->rawX:F

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 54
    .line 55
    .line 56
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->rawY:F

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 59
    .line 60
    .line 61
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->source:I

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->toolMajor:F

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 69
    .line 70
    .line 71
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->toolMinor:F

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 74
    .line 75
    .line 76
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->x:F

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 79
    .line 80
    .line 81
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->y:F

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->xPrecision:F

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 89
    .line 90
    .line 91
    iget v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->yPrecision:F

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeFloat(F)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapCropRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 97
    .line 98
    if-nez v0, :cond_0

    .line 99
    .line 100
    const/4 p2, 0x0

    .line 101
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    const/4 v0, 0x1

    .line 106
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapCropRect:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;

    .line 110
    .line 111
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/SuggestParcelables$OnScreenRect;->writeToParcel(Landroid/os/Parcel;I)V

    .line 112
    .line 113
    .line 114
    :goto_0
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapScaleX:F

    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    .line 117
    .line 118
    .line 119
    iget p2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->bitmapScaleY:F

    .line 120
    .line 121
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    .line 122
    .line 123
    .line 124
    iget-wide v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionEvent;->eventTimeMs:J

    .line 125
    .line 126
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 127
    .line 128
    .line 129
    return-void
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
