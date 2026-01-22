.class public final synthetic Lr2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/b$a;


# instance fields
.field public final synthetic a:Lr2/r;

.field public final synthetic b:Ljava/lang/Iterable;


# direct methods
.method public synthetic constructor <init>(Lr2/r;Ljava/lang/Iterable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/n;->a:Lr2/r;

    iput-object p2, p0, Lr2/n;->b:Ljava/lang/Iterable;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lr2/n;->a:Lr2/r;

    iget-object v1, p0, Lr2/n;->b:Ljava/lang/Iterable;

    invoke-static {v0, v1}, Lr2/r;->g(Lr2/r;Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
