import {render, screen, within} from "../../test-utils.jsx";
import {mockGameAnalysis} from "../../mocks/handlers";
import GameAnalysis from "./index";

describe("GameAnalysis component", () => {
  
  test("renders heading with API data", async () => {
    render(<GameAnalysis gameId={5} />);

    const title = await screen.findByRole("heading", {
      name: new RegExp(`Game analysis - ${mockGameAnalysis.event}`, "i"),
    });
    expect(title).toBeInTheDocument();
  });

  test("renders commentaries table with API data", async () => {
    render(<GameAnalysis gameId={5} />);

    
    const tables = await screen.findAllByRole("table");
    const [commentsTable] = tables;

    const commentHeaders = within(commentsTable).getAllByRole("columnheader");
    expect(commentHeaders.map((h) => h.textContent)).toEqual(
      expect.arrayContaining(["Date", "Title", "Comment"])
    );

    const commentRows = within(commentsTable)
      .getAllByRole("row")
      .filter((row) => within(row).queryAllByRole("cell").length > 0);
    expect(commentRows).toHaveLength(mockGameAnalysis.commentaries.length);

    const firstCommentCells = within(commentRows[0]).getAllByRole("cell");
    expect(firstCommentCells[0]).toHaveTextContent(
      mockGameAnalysis.commentaries[0].createdAt
    );
    expect(firstCommentCells[1]).toHaveTextContent(
      mockGameAnalysis.commentaries[0].title
    );
    expect(firstCommentCells[2]).toHaveTextContent(
      mockGameAnalysis.commentaries[0].text
    );
  });  

  test("renders engine evaluations table", async () => {
    render(<GameAnalysis gameId={5} />);

    const tables = await screen.findAllByRole("table");
    const evaluationsTable = tables[1];

    const evalHeaders = within(evaluationsTable).getAllByRole("columnheader");
    expect(evalHeaders.map((h) => h.textContent)).toEqual(
      expect.arrayContaining(["Move", "Depth", "Mate"])
    );

    const evalRows = within(evaluationsTable)
      .getAllByRole("row")
      .filter((row) => within(row).queryAllByRole("cell").length > 0);
    expect(evalRows).toHaveLength(mockGameAnalysis.evaluations.length);

    const firstEvalCells = within(evalRows[0]).getAllByRole("cell");
    expect(firstEvalCells[0]).toHaveTextContent(
      String(mockGameAnalysis.evaluations[0].move)
    );
    expect(firstEvalCells[1]).toHaveTextContent(
      String(mockGameAnalysis.evaluations[0].depth)
    );
    expect(firstEvalCells[2]).toHaveTextContent(
      String(mockGameAnalysis.evaluations[0].mateIn)
    );
  });
});
