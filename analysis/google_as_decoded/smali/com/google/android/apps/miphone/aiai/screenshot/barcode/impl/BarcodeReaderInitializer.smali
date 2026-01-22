.class public final Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# instance fields
.field private final a:Lnco;

.field private final b:Lhdy;

.field private final c:Lhdy;


# direct methods
.method public constructor <init>(Lnco;Lhdy;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->a:Lnco;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->b:Lhdy;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c:Lhdy;

    .line 9
    .line 10
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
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
.end method

.method private final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfte;

    .line 8
    .line 9
    iget-boolean v0, v0, Lfte;->a:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c:Lhdy;

    .line 14
    .line 15
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lfte;

    .line 20
    .line 21
    iget-boolean v0, v0, Lfte;->l:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->b:Lhdy;

    .line 28
    .line 29
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lgem;

    .line 34
    .line 35
    iget-boolean p0, p0, Lgem;->a:Z

    .line 36
    .line 37
    return p0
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


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->a:Lnco;

    .line 8
    .line 9
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lgeb;

    .line 14
    .line 15
    invoke-virtual {p0}, Lgeb;->b()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->a:Lnco;

    .line 20
    .line 21
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lgeb;

    .line 26
    .line 27
    invoke-virtual {p0}, Lgeb;->c()V

    .line 28
    .line 29
    .line 30
    return-void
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

.method public final k()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->a:Lnco;

    .line 8
    .line 9
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lgeb;

    .line 14
    .line 15
    invoke-virtual {v0}, Lgeb;->b()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->b:Lhdy;

    .line 19
    .line 20
    new-instance v1, Lgec;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v1, p0, v2}, Lgec;-><init>(Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lhdy;->g(Lhel;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;->c:Lhdy;

    .line 30
    .line 31
    new-instance v1, Lgec;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {v1, p0, v2}, Lgec;-><init>(Lcom/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderInitializer;I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, v1}, Lhdy;->g(Lhel;)V

    .line 38
    .line 39
    .line 40
    return-void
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
