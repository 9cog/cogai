.class public final Lbtd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbta;


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Lbtb;

.field public c:D

.field public d:Lpac;

.field public e:Lpac;

.field private final f:Lhdy;

.field private final g:Landroid/hardware/SensorManager;

.field private final h:Landroid/hardware/SensorEventListener;

.field private final i:Landroid/hardware/SensorEventListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkz;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbtd;->a:Llph;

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

.method public constructor <init>(Landroid/content/Context;Lhdy;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 5
    .line 6
    iput-wide v0, p0, Lbtd;->c:D

    .line 7
    .line 8
    new-instance v0, Lbtc;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, p0, v1}, Lbtc;-><init>(Lbtd;I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lbtd;->h:Landroid/hardware/SensorEventListener;

    .line 15
    .line 16
    new-instance v0, Lbtc;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p0, v1}, Lbtc;-><init>(Lbtd;I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lbtd;->i:Landroid/hardware/SensorEventListener;

    .line 23
    .line 24
    iput-object p2, p0, Lbtd;->f:Lhdy;

    .line 25
    .line 26
    const-string p2, "sensor"

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/hardware/SensorManager;

    .line 33
    .line 34
    iput-object p1, p0, Lbtd;->g:Landroid/hardware/SensorManager;

    .line 35
    .line 36
    return-void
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
.method public final a()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lbtd;->c:D

    .line 2
    .line 3
    return-wide v0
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

.method public final b()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lbtd;->e:Lpac;

    .line 3
    .line 4
    iput-object v0, p0, Lbtd;->d:Lpac;

    .line 5
    .line 6
    iget-object v0, p0, Lbtd;->g:Landroid/hardware/SensorManager;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lbtd;->h:Landroid/hardware/SensorEventListener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lbtd;->g:Landroid/hardware/SensorManager;

    .line 16
    .line 17
    iget-object v1, p0, Lbtd;->i:Landroid/hardware/SensorEventListener;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 23
    .line 24
    iput-wide v0, p0, Lbtd;->c:D

    .line 25
    .line 26
    return-void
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

.method public final c(Lpac;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lbtd;->d:Lpac;

    .line 2
    .line 3
    new-instance p1, Lbtb;

    .line 4
    .line 5
    iget-object v0, p0, Lbtd;->f:Lhdy;

    .line 6
    .line 7
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lbsx;

    .line 12
    .line 13
    iget v0, v0, Lbsx;->i:F

    .line 14
    .line 15
    invoke-direct {p1, v0}, Lbtb;-><init>(F)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lbtd;->b:Lbtb;

    .line 19
    .line 20
    iget-object p1, p0, Lbtd;->g:Landroid/hardware/SensorManager;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lbtd;->i:Landroid/hardware/SensorEventListener;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p1, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p1, p0, v1, v0}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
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

.method public final d(Lpac;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lbtd;->e:Lpac;

    .line 2
    .line 3
    iget-object p1, p0, Lbtd;->g:Landroid/hardware/SensorManager;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lbtd;->h:Landroid/hardware/SensorEventListener;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p1, p0, v0, v1}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
