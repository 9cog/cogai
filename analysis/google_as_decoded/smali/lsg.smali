.class public final Llsg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Comparable;
.implements Ljava/io/Serializable;


# instance fields
.field public final a:D

.field public final b:D

.field public final c:D


# direct methods
.method public strictfp constructor <init>()V
    .locals 7

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v1, 0x0

    move-object v0, p0

    .line 2
    invoke-direct/range {v0 .. v6}, Llsg;-><init>(DDD)V

    return-void
.end method

.method public strictfp constructor <init>(DDD)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Llsg;->a:D

    iput-wide p3, p0, Llsg;->b:D

    iput-wide p5, p0, Llsg;->c:D

    return-void
.end method


# virtual methods
.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 10

    .line 1
    check-cast p1, Llsg;

    .line 2
    .line 3
    iget-wide v0, p1, Llsg;->a:D

    .line 4
    .line 5
    iget-wide v2, p0, Llsg;->a:D

    .line 6
    .line 7
    cmpg-double v4, v2, v0

    .line 8
    .line 9
    const/4 v5, -0x1

    .line 10
    if-gez v4, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    cmpg-double v4, v0, v2

    .line 14
    .line 15
    if-gez v4, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-wide v6, p0, Llsg;->b:D

    .line 19
    .line 20
    iget-wide v8, p1, Llsg;->b:D

    .line 21
    .line 22
    cmpg-double v4, v6, v8

    .line 23
    .line 24
    if-gez v4, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    cmpg-double v4, v8, v6

    .line 28
    .line 29
    if-ltz v4, :cond_3

    .line 30
    .line 31
    iget-wide v6, p0, Llsg;->c:D

    .line 32
    .line 33
    iget-wide v8, p1, Llsg;->c:D

    .line 34
    .line 35
    cmpg-double v4, v6, v8

    .line 36
    .line 37
    if-gez v4, :cond_3

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    :goto_0
    cmpl-double v0, v2, v0

    .line 41
    .line 42
    const/4 v5, 0x1

    .line 43
    if-nez v0, :cond_5

    .line 44
    .line 45
    iget-wide v0, p0, Llsg;->b:D

    .line 46
    .line 47
    iget-wide v2, p1, Llsg;->b:D

    .line 48
    .line 49
    cmpl-double v0, v0, v2

    .line 50
    .line 51
    if-nez v0, :cond_5

    .line 52
    .line 53
    iget-wide v0, p0, Llsg;->c:D

    .line 54
    .line 55
    iget-wide p0, p1, Llsg;->c:D

    .line 56
    .line 57
    cmpl-double p0, v0, p0

    .line 58
    .line 59
    if-eqz p0, :cond_4

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    const/4 p0, 0x0

    .line 63
    return p0

    .line 64
    :cond_5
    :goto_1
    return v5
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final strictfp equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Llsg;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Llsg;

    .line 8
    .line 9
    iget-wide v2, p0, Llsg;->a:D

    .line 10
    .line 11
    iget-wide v4, p1, Llsg;->a:D

    .line 12
    .line 13
    cmpl-double v0, v2, v4

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-wide v2, p0, Llsg;->b:D

    .line 18
    .line 19
    iget-wide v4, p1, Llsg;->b:D

    .line 20
    .line 21
    cmpl-double v0, v2, v4

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-wide v2, p0, Llsg;->c:D

    .line 26
    .line 27
    iget-wide p0, p1, Llsg;->c:D

    .line 28
    .line 29
    cmpl-double p0, v2, p0

    .line 30
    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    return v1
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final strictfp hashCode()I
    .locals 8

    .line 1
    iget-wide v0, p0, Llsg;->a:D

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x286

    .line 12
    .line 13
    add-long/2addr v0, v2

    .line 14
    iget-wide v2, p0, Llsg;->b:D

    .line 15
    .line 16
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    const-wide/16 v4, 0x25

    .line 25
    .line 26
    mul-long v6, v0, v4

    .line 27
    .line 28
    add-long/2addr v6, v2

    .line 29
    iget-wide v2, p0, Llsg;->c:D

    .line 30
    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    add-long/2addr v0, v6

    .line 40
    mul-long/2addr v4, v0

    .line 41
    add-long/2addr v4, v2

    .line 42
    add-long/2addr v0, v4

    .line 43
    const/16 p0, 0x20

    .line 44
    .line 45
    ushr-long v2, v0, p0

    .line 46
    .line 47
    xor-long/2addr v0, v2

    .line 48
    long-to-int p0, v0

    .line 49
    return p0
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

.method public final strictfp toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Llsg;->a:D

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v2, p0, Llsg;->b:D

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-wide v1, p0, Llsg;->c:D

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, ")"

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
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
