.class public final Lq3/v2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf5/b;


# static fields
.field private static final d:Le5/d;

.field public static final synthetic e:I


# instance fields
.field private final a:Ljava/util/Map;

.field private final b:Ljava/util/Map;

.field private final c:Le5/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lq3/u2;->a:Lq3/u2;

    sput-object v0, Lq3/v2;->d:Le5/d;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq3/v2;->a:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq3/v2;->b:Ljava/util/Map;

    sget-object v0, Lq3/v2;->d:Le5/d;

    iput-object v0, p0, Lq3/v2;->c:Le5/d;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Class;Le5/d;)Lf5/b;
    .locals 1

    iget-object v0, p0, Lq3/v2;->a:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p0, Lq3/v2;->b:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0
.end method

.method public final b()Lq3/w2;
    .locals 4

    new-instance v0, Lq3/w2;

    new-instance v1, Ljava/util/HashMap;

    iget-object v2, p0, Lq3/v2;->a:Ljava/util/Map;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    new-instance v2, Ljava/util/HashMap;

    iget-object v3, p0, Lq3/v2;->b:Ljava/util/Map;

    invoke-direct {v2, v3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iget-object v3, p0, Lq3/v2;->c:Le5/d;

    invoke-direct {v0, v1, v2, v3}, Lq3/w2;-><init>(Ljava/util/Map;Ljava/util/Map;Le5/d;)V

    return-object v0
.end method
