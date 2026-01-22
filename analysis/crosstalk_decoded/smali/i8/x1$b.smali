.class final Li8/x1$b;
.super Li8/w1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li8/x1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final i:Li8/x1;

.field private final j:Li8/x1$c;

.field private final k:Li8/s;

.field private final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Li8/x1;Li8/x1$c;Li8/s;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Li8/w1;-><init>()V

    iput-object p1, p0, Li8/x1$b;->i:Li8/x1;

    iput-object p2, p0, Li8/x1$b;->j:Li8/x1$c;

    iput-object p3, p0, Li8/x1$b;->k:Li8/s;

    iput-object p4, p0, Li8/x1$b;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Li8/x1$b;->u(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method

.method public u(Ljava/lang/Throwable;)V
    .locals 3

    iget-object p1, p0, Li8/x1$b;->i:Li8/x1;

    iget-object v0, p0, Li8/x1$b;->j:Li8/x1$c;

    iget-object v1, p0, Li8/x1$b;->k:Li8/s;

    iget-object v2, p0, Li8/x1$b;->l:Ljava/lang/Object;

    invoke-static {p1, v0, v1, v2}, Li8/x1;->m(Li8/x1;Li8/x1$c;Li8/s;Ljava/lang/Object;)V

    return-void
.end method
