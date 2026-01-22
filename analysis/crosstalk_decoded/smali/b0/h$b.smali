.class Lb0/h$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/h;->d(Ljava/util/concurrent/Executor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lb0/h;


# direct methods
.method constructor <init>(Lb0/h;)V
    .locals 0

    iput-object p1, p0, Lb0/h$b;->e:Lb0/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lb0/h$b;->e:Lb0/h;

    const/4 v1, 0x0

    iput-object v1, v0, Lb0/h;->f:Ljava/util/List;

    iput-object v1, v0, Lb0/h;->e:Ljava/util/List;

    return-void
.end method
