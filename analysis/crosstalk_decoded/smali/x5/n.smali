.class public Lx5/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lc5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc5/c<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field protected final a:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Lx5/n;

    invoke-static {v0}, Lc5/c;->a(Ljava/lang/Class;)Lc5/c$b;

    move-result-object v0

    const-class v1, Lx5/i;

    invoke-static {v1}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v0

    const-class v1, Landroid/content/Context;

    invoke-static {v1}, Lc5/o;->g(Ljava/lang/Class;)Lc5/o;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc5/c$b;->b(Lc5/o;)Lc5/c$b;

    move-result-object v0

    sget-object v1, Lx5/f0;->a:Lx5/f0;

    invoke-virtual {v0, v1}, Lc5/c$b;->d(Lc5/g;)Lc5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Lc5/c$b;->c()Lc5/c;

    move-result-object v0

    sput-object v0, Lx5/n;->b:Lc5/c;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx5/n;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public declared-synchronized a()Ljava/lang/String;
    .locals 3

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lx5/n;->b()Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "ml_sdk_instance_id"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-object v0

    :cond_0
    :try_start_1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lx5/n;->b()Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "ml_sdk_instance_id"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method protected final b()Landroid/content/SharedPreferences;
    .locals 3

    iget-object v0, p0, Lx5/n;->a:Landroid/content/Context;

    const-string v1, "com.google.mlkit.internal"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method
