.class public final Lixo;
.super Ljava/io/InputStream;
.source "PG"

# interfaces
.implements Lj$/io/InputStreamRetargetInterface;


# static fields
.field private static final c:I


# instance fields
.field public final a:I

.field public final b:I

.field private d:Z

.field private final e:Landroid/media/MediaExtractor;

.field private final f:Landroid/media/MediaCodec;

.field private g:Z

.field private h:Z

.field private i:I

.field private j:Ljava/nio/ByteBuffer;

.field private k:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-wide/16 v1, 0x5

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    long-to-int v0, v0

    .line 10
    sput v0, Lixo;->c:I

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>([B)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/media/MediaExtractor;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/media/MediaExtractor;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lixo;->e:Landroid/media/MediaExtractor;

    .line 10
    .line 11
    new-instance v1, Lixn;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lixn;-><init>([B)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/media/MediaExtractor;->setDataSource(Landroid/media/MediaDataSource;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {v0, p1}, Landroid/media/MediaExtractor;->selectTrack(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/media/MediaExtractor;->getTrackFormat(I)Landroid/media/MediaFormat;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "mime"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "sample-rate"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iput v2, p0, Lixo;->a:I

    .line 40
    .line 41
    const-string v2, "channel-count"

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    iput v2, p0, Lixo;->b:I

    .line 48
    .line 49
    invoke-static {v1}, Landroid/media/MediaCodec;->createDecoderByType(Ljava/lang/String;)Landroid/media/MediaCodec;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, p0, Lixo;->f:Landroid/media/MediaCodec;

    .line 54
    .line 55
    const/4 p0, 0x0

    .line 56
    invoke-virtual {v1, v0, p0, p0, p1}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/media/MediaCodec;->start()V

    .line 60
    .line 61
    .line 62
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lixo;->e:Landroid/media/MediaExtractor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/MediaExtractor;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lixo;->f:Landroid/media/MediaCodec;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lixo;->f:Landroid/media/MediaCodec;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/media/MediaCodec;->release()V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final read()I
    .locals 2

    const/4 v0, 0x1

    .line 1
    new-array v1, v0, [B

    invoke-virtual {p0, v1}, Lixo;->read([B)I

    move-result p0

    if-eq p0, v0, :cond_0

    return p0

    :cond_0
    const/4 p0, 0x0

    aget-byte p0, v1, p0

    return p0
.end method

.method public final read([B)I
    .locals 2

    const/4 v0, 0x0

    .line 2
    array-length v1, p1

    invoke-virtual {p0, p1, v0, v1}, Lixo;->read([BII)I

    move-result p0

    return p0
.end method

.method public final read([BII)I
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 3
    iget-boolean v2, v0, Lixo;->h:Z

    if-eqz v2, :cond_1

    iget-boolean v2, v0, Lixo;->g:Z

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    return v0

    :cond_1
    :goto_0
    array-length v2, v1

    sub-int v2, v2, p2

    move/from16 v3, p3

    .line 4
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    const/4 v3, 0x0

    move v4, v2

    move v5, v3

    move/from16 v2, p2

    :goto_1
    iget-boolean v6, v0, Lixo;->h:Z

    if-nez v6, :cond_d

    if-lez v4, :cond_d

    iget-boolean v6, v0, Lixo;->g:Z

    const/4 v7, 0x4

    const/4 v8, 0x1

    if-nez v6, :cond_6

    iget-object v6, v0, Lixo;->f:Landroid/media/MediaCodec;

    sget v9, Lixo;->c:I

    int-to-long v9, v9

    .line 5
    invoke-virtual {v6, v9, v10}, Landroid/media/MediaCodec;->dequeueInputBuffer(J)I

    move-result v12

    if-ltz v12, :cond_4

    iget-object v6, v0, Lixo;->f:Landroid/media/MediaCodec;

    iget-object v9, v0, Lixo;->e:Landroid/media/MediaExtractor;

    .line 6
    invoke-virtual {v6, v12}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    move-result-object v6

    .line 7
    invoke-virtual {v9, v6, v3}, Landroid/media/MediaExtractor;->readSampleData(Ljava/nio/ByteBuffer;I)I

    move-result v6

    if-gez v6, :cond_2

    const-wide/16 v9, 0x0

    move v14, v3

    move v6, v8

    move-wide v15, v9

    goto :goto_2

    .line 8
    :cond_2
    iget-object v9, v0, Lixo;->e:Landroid/media/MediaExtractor;

    .line 9
    invoke-virtual {v9}, Landroid/media/MediaExtractor;->getSampleTime()J

    move-result-wide v9

    move v14, v6

    move-wide v15, v9

    move v6, v3

    .line 10
    :goto_2
    iget-object v11, v0, Lixo;->f:Landroid/media/MediaCodec;

    if-eq v8, v6, :cond_3

    move/from16 v17, v3

    goto :goto_3

    :cond_3
    move/from16 v17, v7

    :goto_3
    const/4 v13, 0x0

    .line 11
    invoke-virtual/range {v11 .. v17}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    if-nez v6, :cond_5

    iget-object v6, v0, Lixo;->e:Landroid/media/MediaExtractor;

    .line 12
    invoke-virtual {v6}, Landroid/media/MediaExtractor;->advance()Z

    :cond_4
    move v6, v3

    :cond_5
    iput-boolean v6, v0, Lixo;->g:Z

    :cond_6
    iget v6, v0, Lixo;->i:I

    if-nez v6, :cond_a

    iget-object v6, v0, Lixo;->j:Ljava/nio/ByteBuffer;

    if-nez v6, :cond_9

    .line 13
    new-instance v6, Landroid/media/MediaCodec$BufferInfo;

    invoke-direct {v6}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    iget-object v9, v0, Lixo;->f:Landroid/media/MediaCodec;

    sget v10, Lixo;->c:I

    int-to-long v10, v10

    .line 14
    invoke-virtual {v9, v6, v10, v11}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    move-result v9

    iput v9, v0, Lixo;->k:I

    if-ltz v9, :cond_8

    iget-object v10, v0, Lixo;->f:Landroid/media/MediaCodec;

    .line 15
    invoke-virtual {v10, v9}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    move-result-object v9

    iput-object v9, v0, Lixo;->j:Ljava/nio/ByteBuffer;

    .line 16
    iget v9, v6, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 17
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/2addr v6, v7

    if-eqz v6, :cond_7

    iput-boolean v8, v0, Lixo;->d:Z

    :cond_7
    move v6, v9

    goto :goto_4

    :cond_8
    move v7, v3

    goto :goto_5

    :cond_9
    move v6, v3

    .line 18
    :cond_a
    :goto_4
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    move-result v7

    iget-object v9, v0, Lixo;->j:Ljava/nio/ByteBuffer;

    if-eqz v9, :cond_b

    .line 19
    invoke-virtual {v9, v1, v2, v7}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    sub-int/2addr v6, v7

    iput v6, v0, Lixo;->i:I

    :cond_b
    iget v6, v0, Lixo;->i:I

    if-nez v6, :cond_c

    iget-object v6, v0, Lixo;->f:Landroid/media/MediaCodec;

    iget v9, v0, Lixo;->k:I

    .line 20
    invoke-virtual {v6, v9, v3}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    const/4 v6, 0x0

    iput-object v6, v0, Lixo;->j:Ljava/nio/ByteBuffer;

    iget-boolean v6, v0, Lixo;->d:Z

    if-eqz v6, :cond_c

    iput-boolean v8, v0, Lixo;->h:Z

    :cond_c
    :goto_5
    sub-int/2addr v4, v7

    add-int/2addr v2, v7

    add-int/2addr v5, v7

    goto/16 :goto_1

    :cond_d
    return v5
.end method

.method public final synthetic transferTo(Ljava/io/OutputStream;)J
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/io/DesugarInputStream;->transferTo(Ljava/io/InputStream;Ljava/io/OutputStream;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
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
