.class final synthetic Lc5/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final e:Ljava/util/Map$Entry;

.field private final f:Li5/a;


# direct methods
.method private constructor <init>(Ljava/util/Map$Entry;Li5/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc5/r;->e:Ljava/util/Map$Entry;

    iput-object p2, p0, Lc5/r;->f:Li5/a;

    return-void
.end method

.method public static a(Ljava/util/Map$Entry;Li5/a;)Ljava/lang/Runnable;
    .locals 1

    new-instance v0, Lc5/r;

    invoke-direct {v0, p0, p1}, Lc5/r;-><init>(Ljava/util/Map$Entry;Li5/a;)V

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc5/r;->e:Ljava/util/Map$Entry;

    iget-object v1, p0, Lc5/r;->f:Li5/a;

    invoke-static {v0, v1}, Lc5/s;->c(Ljava/util/Map$Entry;Li5/a;)V

    return-void
.end method
