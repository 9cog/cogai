.class final Lo3/t0;
.super Lo3/r0;
.source "SourceFile"


# instance fields
.field private final g:Lo3/v0;


# direct methods
.method constructor <init>(Lo3/v0;I)V
    .locals 1

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0, p2}, Lo3/r0;-><init>(II)V

    iput-object p1, p0, Lo3/t0;->g:Lo3/v0;

    return-void
.end method


# virtual methods
.method protected final b(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo3/t0;->g:Lo3/v0;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
