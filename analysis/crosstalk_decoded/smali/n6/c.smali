.class public final synthetic Ln6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ln6/d;

.field public final synthetic f:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Ln6/d;Ljava/util/Map;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/c;->e:Ln6/d;

    iput-object p2, p0, Ln6/c;->f:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Ln6/c;->e:Ln6/d;

    iget-object v1, p0, Ln6/c;->f:Ljava/util/Map;

    invoke-static {v0, v1}, Ln6/d;->c(Ln6/d;Ljava/util/Map;)V

    return-void
.end method
