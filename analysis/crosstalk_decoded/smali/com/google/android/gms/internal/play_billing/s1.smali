.class public final Lcom/google/android/gms/internal/play_billing/s1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static volatile b:Lcom/google/android/gms/internal/play_billing/s1;

.field static final c:Lcom/google/android/gms/internal/play_billing/s1;


# instance fields
.field private final a:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/google/android/gms/internal/play_billing/s1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/play_billing/s1;-><init>(Z)V

    sput-object v0, Lcom/google/android/gms/internal/play_billing/s1;->c:Lcom/google/android/gms/internal/play_billing/s1;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/s1;->a:Ljava/util/Map;

    return-void
.end method

.method constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/s1;->a:Ljava/util/Map;

    return-void
.end method

.method public static a()Lcom/google/android/gms/internal/play_billing/s1;
    .locals 2

    const-class v0, Lcom/google/android/gms/internal/play_billing/s1;

    sget-object v1, Lcom/google/android/gms/internal/play_billing/s1;->b:Lcom/google/android/gms/internal/play_billing/s1;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/play_billing/s1;->b:Lcom/google/android/gms/internal/play_billing/s1;

    if-eqz v1, :cond_1

    monitor-exit v0

    return-object v1

    :cond_1
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/a2;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v1

    sput-object v1, Lcom/google/android/gms/internal/play_billing/s1;->b:Lcom/google/android/gms/internal/play_billing/s1;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method


# virtual methods
.method public final b(Lcom/google/android/gms/internal/play_billing/m3;I)Lcom/google/android/gms/internal/play_billing/f2;
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/play_billing/r1;

    invoke-direct {v0, p1, p2}, Lcom/google/android/gms/internal/play_billing/r1;-><init>(Ljava/lang/Object;I)V

    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/s1;->a:Ljava/util/Map;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/play_billing/f2;

    return-object p1
.end method
